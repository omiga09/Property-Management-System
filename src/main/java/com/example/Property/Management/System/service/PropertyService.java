package com.example.Property.Management.System.service;

import com.example.Property.Management.System.dto.RealPropertyDto;
import com.example.Property.Management.System.dto.PurchaseRequestDto;
import com.example.Property.Management.System.dto.SellerDto;
import com.example.Property.Management.System.entity.PurchaseRequest;
import com.example.Property.Management.System.entity.RealProperty;
import com.example.Property.Management.System.entity.Seller;
import com.example.Property.Management.System.enums.PropertyStatus;
import com.example.Property.Management.System.repository.PurchaseRequestRepository;
import com.example.Property.Management.System.repository.RealPropertyRepository;
import com.example.Property.Management.System.repository.SellerRepository;
import com.example.Property.Management.System.JwtUtil;
import org.springframework.security.access.AccessDeniedException;
import com.example.Property.Management.System.exception.ResourceNotFoundException;


import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class PropertyService {

    private final RealPropertyRepository realPropertyRepository;
    private final PurchaseRequestRepository purchaseRequestRepository;
    private final SellerRepository sellerRepository;
    private final JwtUtil jwtUtil;

    @Autowired
    public PropertyService(RealPropertyRepository realPropertyRepository,
                           PurchaseRequestRepository purchaseRequestRepository,
                           SellerRepository sellerRepository,
                           JwtUtil jwtUtil) {
        this.realPropertyRepository = realPropertyRepository;
        this.purchaseRequestRepository = purchaseRequestRepository;
        this.sellerRepository = sellerRepository;
        this.jwtUtil = jwtUtil;
    }

    public RealPropertyDto convertToDto(RealProperty property) {
        SellerDto sellerDto = null;
        Seller seller = property.getSeller();

        if (seller != null) {
            sellerDto = new SellerDto();
            sellerDto.setId(seller.getId());
            sellerDto.setName(seller.getName());
            sellerDto.setEmail(seller.getEmail());
            sellerDto.setPhoneNumber(seller.getPhoneNumber());
        }

        RealPropertyDto dto = new RealPropertyDto();
        dto.setId(property.getId().intValue());
        dto.setTitle(property.getTitle());
        dto.setLocation(property.getLocation());
        dto.setPrice(property.getPrice());
        dto.setSize(property.getSize());
        dto.setDescription(property.getDescription());
        dto.setStatus(property.getStatus());
        dto.setPropertyType(property.getPropertyType());
        dto.setDateListed(property.getDateListed());
        dto.setSeller(sellerDto);

        return dto;
    }

    public RealProperty markAsSold(Integer propertyId) {
        RealProperty property = realPropertyRepository.findById(propertyId)
                .orElseThrow(() -> new RuntimeException("Property not found"));
        property.setStatus(PropertyStatus.SOLD);
        return realPropertyRepository.save(property);
    }

    public List<RealProperty> getAllProperties() {
        return realPropertyRepository.findAll();
    }

    public RealPropertyDto getPropertyById(Integer id, String email) {
        RealProperty property = realPropertyRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Property not found"));

        if (!property.getSeller().getEmail().equals(email)) {
            throw new AccessDeniedException("You're not allowed to view this property.");
        }

        return convertToDto(property);
    }


    public RealProperty createProperty(RealPropertyDto dto, String token) {
        Integer sellerId = jwtUtil.extractSellerId(token);
        Seller seller = sellerRepository.findById(sellerId)
                .orElseThrow(() -> new RuntimeException("Seller not found with ID: " + sellerId));

        RealProperty property = new RealProperty();
        property.setSeller(seller);
        property.setTitle(dto.getTitle());
        property.setDescription(dto.getDescription());
        property.setLocation(dto.getLocation());
        property.setSize(dto.getSize());
        property.setPrice(dto.getPrice());
        property.setStatus(dto.getStatus());
        property.setPropertyType(dto.getPropertyType());
        property.setDateListed(LocalDateTime.now());

        return realPropertyRepository.save(property);
    }

    @Transactional
    public PurchaseRequest createPurchaseRequest(PurchaseRequestDto dto) {
        RealProperty property = realPropertyRepository.findById(dto.getPropertyId())
                .orElseThrow(() -> new RuntimeException("Property not found"));
        PurchaseRequest request = new PurchaseRequest();
        request.setBuyerName(dto.getBuyerName());
        request.setBuyerEmail(dto.getBuyerEmail());
        request.setMessage(dto.getMessage());
        request.setTimestamp(LocalDateTime.now());
        request.setProperty(property);
        return purchaseRequestRepository.save(request);
    }


    @Transactional
    public void deleteProperty(Integer propertyId, String emailFromToken) {
        RealProperty property = realPropertyRepository.findById(propertyId)
                .orElseThrow(() -> new ResourceNotFoundException("Property not found"));

        String ownerEmail = property.getSeller().getEmail();
        if (!ownerEmail.equals(emailFromToken)) {
            throw new AccessDeniedException("You don't have permission to delete this property");
        }

        realPropertyRepository.delete(property);
    }


    public RealProperty applyPatch(Integer id, Map<String, Object> updates, String email) {
        RealProperty property = realPropertyRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Property not found"));

        if (updates.containsKey("status")) {
            String statusValue = updates.get("status").toString().toUpperCase();
            try {
                PropertyStatus status = PropertyStatus.valueOf(statusValue);
                property.setStatus(status);
            } catch (IllegalArgumentException e) {
                throw new RuntimeException("Invalid status value: " + statusValue);
            }
        }

        if (updates.containsKey("location")) {
            property.setLocation(updates.get("location").toString());
        }

        if (updates.containsKey("price")) {
            try {
                double price = Double.parseDouble(updates.get("price").toString());
                if (price < 0) throw new IllegalArgumentException();
                property.setPrice(price);
            } catch (Exception e) {
                throw new RuntimeException("Invalid price value");
            }
        }

        if (updates.containsKey("size")) {
            try {
                double size = Double.parseDouble(updates.get("size").toString());
                property.setSize(size);
            } catch (Exception e) {
                throw new RuntimeException("Invalid size value");
            }
        }

        return realPropertyRepository.save(property);
    }

    public List<RealPropertyDto> searchProperties(String type, String location, Double minPrice, Double maxPrice, String email) {
        List<RealProperty> filtered = realPropertyRepository.findAll().stream()
                .filter(p -> type == null || (p.getPropertyType() != null && p.getPropertyType().name().equalsIgnoreCase(type)))
                .filter(p -> location == null || (p.getLocation() != null && p.getLocation().equalsIgnoreCase(location)))
                .filter(p -> minPrice == null || p.getPrice() >= minPrice)
                .filter(p -> maxPrice == null || p.getPrice() <= maxPrice)
                .collect(Collectors.toList());

        return filtered.stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }
}
