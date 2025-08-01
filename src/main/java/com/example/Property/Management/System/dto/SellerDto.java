package com.example.Property.Management.System.dto;

import jakarta.validation.constraints.*;

import java.time.LocalDateTime;

public class SellerDto {

    @Null(message = "Seller ID not required")
    private Integer id;

    @NotBlank(message = "Seller name must not be blank")
    private String name;

    @NotBlank(message = "Seller email must not be blank")
    @Email(message = "Invalid email format")
    private String email;

    @NotBlank(message = "Phone number is required")
    @Pattern(regexp = "\\+?[0-9]{7,15}", message = "Invalid phone number format")
    private String phoneNumber;

    private LocalDateTime registrationDate;

    @NotBlank(message = "Password must not be blank")
    private String password;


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

    public LocalDateTime getRegistrationDate() {
        return registrationDate;
    }
    public void setRegistrationDate(LocalDateTime registrationDate) {
        this.registrationDate = registrationDate;
    }
    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }

}
