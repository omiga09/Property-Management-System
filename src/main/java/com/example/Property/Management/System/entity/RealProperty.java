package com.example.Property.Management.System.entity;

import com.example.Property.Management.System.enums.PropertyStatus;
import com.example.Property.Management.System.enums.PropertyType;
import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "real_property")
public class RealProperty {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank(message = "Property title is required")
    private String title;

    @NotBlank(message = "Description is required")
    @Size(max = 2000, message = "Description must be less than 2000 characters")
    @Column(length = 2000)
    private String description;

    @NotNull(message = "Property type must be specified")
    @Enumerated(EnumType.STRING)
    private PropertyType propertyType;

    @NotBlank(message = "Location is required")
    private String location;

    @NotNull(message = "Size must be specified")
    @Min(value = 0, message = "Size must be positive")
    private Double size;

    @NotNull(message = "Price is required")
    @Min(value = 0, message = "Price must be positive")
    private Double price;

    @Enumerated(EnumType.STRING)
    private PropertyStatus status = PropertyStatus.AVAILABLE;

    @CreationTimestamp
    private LocalDateTime dateListed;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "seller_id", nullable = false)
    @NotNull(message = "Seller is required")
    @JsonBackReference
    private Seller seller;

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

    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }

    public PropertyType getPropertyType() {
        return propertyType;
    }
    public void setPropertyType(PropertyType propertyType) {
        this.propertyType = propertyType;
    }

    public String getLocation() {
        return location;
    }
    public void setLocation(String location) {
        this.location = location;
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
    public void setPrice(Double price) {
        this.price = price;
    }

    public PropertyStatus getStatus() {
        return status;
    }
    public void setStatus(PropertyStatus status) {
        this.status = status;
    }

    public LocalDateTime getDateListed() {
        return dateListed;
    }
    public void setDateListed(LocalDateTime dateListed) {
        this.dateListed = dateListed;
    }

    public Seller getSeller() {
        return seller;
    }
    public void setSeller(Seller seller) {
        this.seller = seller;
    }
}
