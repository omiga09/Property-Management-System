package com.example.Property.Management.System.repository;

import com.example.Property.Management.System.entity.PurchaseRequest;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PurchaseRequestRepository extends JpaRepository<PurchaseRequest, Integer> {
        List<PurchaseRequest> findByBuyerEmail(String buyerEmail);
        List<PurchaseRequest> findByPropertyId(Integer propertyId);


    }

