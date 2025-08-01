package com.example.Property.Management.System.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Seller {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank(message = "Seller name is required")
    private String name;

    @Email(message = "Email must be valid")
    private String email;

    @NotBlank(message = "Phone number is required")
    @Pattern(regexp = "^\\+?\\d{10,15}$", message = "Phone number must be numeric and between 10 to 15 digits")
    private String phoneNumber;

    private LocalDateTime registrationDate;

    @NotBlank(message = "Password is required")
    private String password;

    @OneToMany(
            mappedBy = "seller",
            cascade = CascadeType.ALL,
            orphanRemoval = true,
            fetch = FetchType.EAGER
    )

    @JsonManagedReference
    private List<RealProperty> properties = new ArrayList<>();


    @PrePersist
    protected void onCreate() {
        this.registrationDate = LocalDateTime.now();
    }


    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public LocalDateTime getRegistrationDate() {
        return registrationDate; }
    public void setRegistrationDate(LocalDateTime registrationDate) {
        this.registrationDate = registrationDate; }

    public List<RealProperty> getProperties() {
        return properties;
    }
    public void setProperties(List<RealProperty> properties) {
        this.properties = properties;
    }

     void addProperty(RealProperty property) {
        if (!properties.contains(property)) {
            properties.add(property);
            property.setSeller(this);
        }
    }

    public void removeProperty(RealProperty property) {
        properties.remove(property);
        property.setSeller(null);
    }
}
