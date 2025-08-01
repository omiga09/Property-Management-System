package com.example.Property.Management.System.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class PurchaseRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String buyerName;

    @Column(nullable = false)
    private String buyerEmail;

    @Column(length = 2000)
    private String message;

    private LocalDateTime timestamp;

    @ManyToOne
    @JoinColumn(name = "property_id", nullable = true)
    private RealProperty property;

    // Getters and Setters
    public Integer getId() { return id; }
    public void setId(Integer id) {
        this.id = id;
    }

    public String getBuyerName() {
        return buyerName;
    }

    public void setBuyerName(String buyerName) {
        this.buyerName = buyerName;
    }

    public String getBuyerEmail() {
        return buyerEmail;
    }

    public void setBuyerEmail(String buyerEmail) {
        this.buyerEmail = buyerEmail;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public RealProperty getProperty() {
        return property;
    }
    public void setProperty(RealProperty property) { this.property = property; }
}
