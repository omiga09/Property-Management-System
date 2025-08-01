package com.example.Property.Management.System.controller;

import com.example.Property.Management.System.entity.PurchaseRequest;
import com.example.Property.Management.System.dto.PurchaseRequestDto;
import com.example.Property.Management.System.service.PurchaseRequestService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/api/purchase")
public class PurchaseController {

    private final PurchaseRequestService purchaseRequestService;

    @Autowired
    public PurchaseController(PurchaseRequestService purchaseRequestService) {
        this.purchaseRequestService = purchaseRequestService;
    }

    @PostMapping
    public ResponseEntity<PurchaseRequest> submitPurchaseRequest(@Valid @RequestBody PurchaseRequestDto requestDto) {
        PurchaseRequest request = purchaseRequestService.createPurchaseRequest(requestDto);
        return ResponseEntity.ok(request);
    }
}

