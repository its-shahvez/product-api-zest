package com.zest.product_api.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;

/**
 * Represents a product stored in the system.
 */
@Entity
@Table(name = "product")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "product_name", nullable = false)
    private String productName;

    @Column(name = "created_by", nullable = false)
    private String createdBy;

    @Column(name = "created_on", nullable = false)
    private LocalDateTime createdOn;

    @Column(name = "modified_by")
    private String modifiedBy;

    @Column(name = "modified_on")
    private LocalDateTime modifiedOn;

    public Product() {
    }

    public Product(String productName, String createdBy) {
        this.productName = productName;
        this.createdBy = createdBy;
        this.createdOn = LocalDateTime.now();
    }

    public Integer getId() {
        return id;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public LocalDateTime getCreatedOn() {
        return createdOn;
    }

    public String getModifiedBy() {
        return modifiedBy;
    }

    public void setModifiedBy(String modifiedBy) {
        this.modifiedBy = modifiedBy;
        this.modifiedOn = LocalDateTime.now();
    }

    public LocalDateTime getModifiedOn() {
        return modifiedOn;
    }

    @PrePersist
    public void onCreate() {
        this.createdOn = java.time.LocalDateTime.now();
    }

    @PreUpdate
    public void onUpdate() {
        this.modifiedOn = java.time.LocalDateTime.now();
    }
}