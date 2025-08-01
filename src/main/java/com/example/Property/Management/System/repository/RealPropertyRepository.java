package com.example.Property.Management.System.repository;

import com.example.Property.Management.System.entity.RealProperty;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RealPropertyRepository extends JpaRepository<RealProperty, Integer> {

    List<RealProperty> findBySellerEmail(String email);
    List<RealProperty> findBySellerId(Integer id);
    Page<RealProperty> findBySellerEmail(String email, Pageable pageable);

}
