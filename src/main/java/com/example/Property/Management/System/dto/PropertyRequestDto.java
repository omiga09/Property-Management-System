package com.example.Property.Management.System.dto;

import com.example.Property.Management.System.enums.PropertyStatus;
import com.example.Property.Management.System.enums.PropertyType;

public class PropertyRequestDto {
    private String title;
    private String description;
    private String location;
    private Double size;
    private Double price;
    private PropertyStatus status;
    private PropertyType propertyType;
    private Integer sellerId;

    // Getters
    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getLocation() {
        return location;
    }

    public Double getSize() {
        return size;
    }

    public void setSize(Double size) {
        this.size = size;
    }

    public Double getPrice() {
        return price;
    }

    public PropertyStatus getStatus() {
        return status;
    }

    public PropertyType getPropertyType() {
        return propertyType;
    }

    public Integer getSellerId() {
        return sellerId;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public void setStatus(PropertyStatus status) {
        this.status = status;
    }

    public void setPropertyType(PropertyType propertyType) {
        this.propertyType = propertyType;
    }

    public void setSellerId(Integer sellerId) {
        this.sellerId = sellerId;
    }
}
