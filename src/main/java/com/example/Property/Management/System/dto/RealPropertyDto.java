package com.example.Property.Management.System.dto;

import com.example.Property.Management.System.enums.PropertyStatus;
import com.example.Property.Management.System.enums.PropertyType;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;

import java.time.LocalDateTime;

public class RealPropertyDto {

    @Valid
    private SellerDto seller;

    @Null(message = "Id must not be null")
    @Min(value = 1, message = "Id must be greater than 0")
    private Integer id;

    @NotBlank(message = "Title must not be blank")
    @Size(max = 100, message = "Title must not exceed 100 characters")
    private String title;

    @NotBlank(message = "Location must not be blank")
    @Size(max = 255, message = "Location must not exceed 255 characters")
    private String location;

    @NotNull(message = "Price must not be null")
    @DecimalMin(value = "0.0", inclusive = false, message = "Price must be greater than 0")
    private Double price;

    @NotNull(message = "Status must not be null")
    private PropertyStatus status;

    @NotNull(message = "Property type must not be null")
    private PropertyType propertyType;

    @NotBlank(message = "Description must not be blank")
    @Size(max = 2000, message = "Description must not exceed 2000 characters")
    private String description;

    @NotNull(message = "Size must not be null")
    @DecimalMin(value = "0.0", inclusive = true, message = "Size must be positive")
    private Double size;

    @PastOrPresent(message = "Date listed must be today or earlier")
    private LocalDateTime dateListed;

    // Getters and setters
    public SellerDto getSeller() {
        return seller;
    }
    public void setSeller(SellerDto seller) {
        this.seller = seller;
    }

    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }

    public String getLocation() {
        return location;
    }
    public void setLocation(String location) {
        this.location = location;
    }

    public Double getPrice() {
        return price;
    }
    public void setPrice(Double price) {
        this.price = price;
    }

    public PropertyStatus getStatus() {
        return status;
    }
    public void setStatus(PropertyStatus status) {
        this.status = status;
    }

    public PropertyType getPropertyType() {
        return propertyType;
    }
    public void setPropertyType(PropertyType propertyType) {
        this.propertyType = propertyType;
    }


    public Double getSize() {
        return size;
    }
    public void setSize(Double size) {
        this.size = size;
    }

    public LocalDateTime getDateListed() {
        return dateListed;
    }
    public void setDateListed(LocalDateTime dateListed) {
        this.dateListed = dateListed;
    }
    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }
}
