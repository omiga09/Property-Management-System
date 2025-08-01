package com.example.Property.Management.System.controller;

import com.example.Property.Management.System.dto.SellerDto;
import com.example.Property.Management.System.entity.Seller;
import com.example.Property.Management.System.service.SellerService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/sellers")
public class SellerController {

    private final SellerService sellerService;

    @Autowired
    public SellerController(SellerService sellerService) {
        this.sellerService = sellerService;
    }

    @PostMapping("/register")
    public Seller registerSeller(@RequestBody @Valid SellerDto sellerDto) {
        return sellerService.registerSeller(sellerDto);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getSellerById(@PathVariable Integer id) {
        try {
            Seller seller = sellerService.getSellerById(id);
            return ResponseEntity.ok(seller);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Seller with ID " + id + " not found.");
        }
    }

    @GetMapping
    public List<Seller> getAllSellers() {
        return sellerService.getAllSellers();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteSeller(@PathVariable Integer id) {
        try {
            sellerService.deleteSeller(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Seller with ID " + id + " not found.");
        }
    }
}
