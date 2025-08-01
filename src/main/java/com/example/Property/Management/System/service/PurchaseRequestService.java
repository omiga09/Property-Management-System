package com.example.Property.Management.System.service;

import com.example.Property.Management.System.dto.PurchaseRequestDto;
import com.example.Property.Management.System.entity.PurchaseRequest;
import com.example.Property.Management.System.entity.RealProperty;
import com.example.Property.Management.System.repository.PurchaseRequestRepository;
import com.example.Property.Management.System.repository.RealPropertyRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class PurchaseRequestService {

    private final PurchaseRequestRepository purchaseRequestRepository;
    private final RealPropertyRepository realPropertyRepository;

    public PurchaseRequestService(PurchaseRequestRepository purchaseRequestRepository,
                                  RealPropertyRepository realPropertyRepository) {
        this.purchaseRequestRepository = purchaseRequestRepository;
        this.realPropertyRepository = realPropertyRepository;
    }

    public PurchaseRequest createPurchaseRequest(PurchaseRequestDto dto) {
        RealProperty property = null;


        if (dto.getPropertyId() != null) {
            property = realPropertyRepository.findById(dto.getPropertyId())
                    .orElse(null);
        }

        PurchaseRequest request = new PurchaseRequest();
        request.setBuyerName(dto.getBuyerName());
        request.setBuyerEmail(dto.getBuyerEmail());
        request.setMessage(dto.getMessage());
        request.setTimestamp(LocalDateTime.now());
        request.setProperty(property);

        return purchaseRequestRepository.save(request);
    }
}
