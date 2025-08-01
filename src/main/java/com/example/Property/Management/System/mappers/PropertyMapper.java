package com.example.Property.Management.System.mappers;

import com.example.Property.Management.System.dto.RealPropertyDto;
import com.example.Property.Management.System.dto.PropertyRequestDto;
import com.example.Property.Management.System.entity.RealProperty;
import com.example.Property.Management.System.entity.Seller;
import org.springframework.stereotype.Component;

@Component
public class PropertyMapper {

    public RealPropertyDto toDto(RealProperty entity) {
        if (entity == null) {
            return null;
        }

        RealPropertyDto dto = new RealPropertyDto();
        dto.setId(entity.getId() != null ? entity.getId().intValue() : null);
        dto.setTitle(entity.getTitle());
        dto.setLocation(entity.getLocation());
        dto.setSize(entity.getSize());
        dto.setPrice(entity.getPrice());
        dto.setStatus(entity.getStatus());

        return dto;
    }


    public RealProperty toEntity(RealPropertyDto dto) {
        RealProperty property = new RealProperty();
        property.setTitle(dto.getTitle());
        property.setDescription(dto.getDescription());
        property.setLocation(dto.getLocation());
        property.setSize(dto.getSize());
        property.setPrice(dto.getPrice());
        property.setStatus(dto.getStatus());
        property.setPropertyType(dto.getPropertyType());
        property.setDateListed(dto.getDateListed());

        if (dto.getSeller() != null) {
            Seller seller = new Seller();
            seller.setId(dto.getSeller().getId());
            property.setSeller(seller);
        }

        return property;
    }
}
