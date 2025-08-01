package com.example.Property.Management.System.service;

import com.example.Property.Management.System.entity.RealProperty;
import com.example.Property.Management.System.entity.Seller;
import com.example.Property.Management.System.dto.SellerDto;
import com.example.Property.Management.System.repository.RealPropertyRepository;
import com.example.Property.Management.System.repository.SellerRepository;
import com.example.Property.Management.System.exception.ResourceNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class SellerService {

    private final SellerRepository sellerRepository;
    private final RealPropertyRepository realPropertyRepository;
    private final PasswordEncoder passwordEncoder;

    @Autowired
    public SellerService(SellerRepository sellerRepository,
                         RealPropertyRepository realPropertyRepository,
                         PasswordEncoder passwordEncoder) {
        this.sellerRepository = sellerRepository;
        this.realPropertyRepository = realPropertyRepository;
        this.passwordEncoder = passwordEncoder;
    }


    public Seller convertToEntity(SellerDto dto) {
        Seller seller = new Seller();
        seller.setName(dto.getName());
        seller.setEmail(dto.getEmail());
        seller.setPhoneNumber(dto.getPhoneNumber());
        seller.setRegistrationDate(LocalDateTime.now());

        String hashedPassword = passwordEncoder.encode(dto.getPassword());
        seller.setPassword(hashedPassword);

        return seller;
    }

    public Seller registerSeller(SellerDto dto) {
        if (sellerRepository.existsByEmail(dto.getEmail())) {
            throw new IllegalArgumentException("Seller already registered with email: " + dto.getEmail());
        }

        Seller seller = convertToEntity(dto);
        return sellerRepository.save(seller);
    }

    public Seller getSellerById(Integer id) {
        return sellerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Seller not found with ID: " + id));
    }

    public List<Seller> getAllSellers() {
        return sellerRepository.findAll();
    }

    @Transactional
    public void deleteSeller(Integer id) {
        Seller seller = sellerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Seller not found with ID: " + id));

        List<RealProperty> properties = realPropertyRepository.findBySellerId(id);
        properties.forEach(property -> property.setSeller(null));

        sellerRepository.delete(seller);
    }
}
