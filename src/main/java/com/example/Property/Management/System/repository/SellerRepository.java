package com.example.Property.Management.System.repository;


import com.example.Property.Management.System.entity.Seller;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SellerRepository extends JpaRepository<Seller, Integer> {
        boolean existsByEmail(String email);
        Seller findByEmail(String email);
    }
