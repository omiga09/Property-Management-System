package com.example.Property.Management.System.mappers;

import com.example.Property.Management.System.dto.SellerDto;
import com.example.Property.Management.System.entity.Seller;
import org.springframework.stereotype.Component;

@Component
public class SellerMapper {

    public SellerDto toDto(Seller seller) {
        if (seller == null) {
            return null;
        }

        SellerDto dto = new SellerDto();
        dto.setId(seller.getId());
        dto.setName(seller.getName());
        dto.setEmail(seller.getEmail());
        dto.setPhoneNumber(seller.getPhoneNumber());
        dto.setRegistrationDate(seller.getRegistrationDate());

        return dto;
    }

    public Seller toEntity(SellerDto dto) {
        if (dto == null) {
            return null;
        }

        Seller seller = new Seller();
        seller.setId(dto.getId()); //
        seller.setName(dto.getName());
        seller.setEmail(dto.getEmail());
        seller.setPhoneNumber(dto.getPhoneNumber());
        seller.setPassword(dto.getPassword());


        if (dto.getRegistrationDate() != null) {
            seller.setRegistrationDate(dto.getRegistrationDate());
        } else {
            seller.setRegistrationDate(java.time.LocalDateTime.now());
        }

        return seller;
    }
}
