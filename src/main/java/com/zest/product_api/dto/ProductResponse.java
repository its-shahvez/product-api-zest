package com.zest.product_api.dto;

import java.time.LocalDateTime;

/**
 * Represents product data returned to the client.
 */
public class ProductResponse {

    private Integer id;
    private String productName;
    private String createdBy;
    private LocalDateTime createdOn;
    private String modifiedBy;
    private LocalDateTime modifiedOn;

    public ProductResponse() {
    }

    public ProductResponse(Integer id, String productName,
                           String createdBy, LocalDateTime createdOn,
                           String modifiedBy, LocalDateTime modifiedOn) {
        this.id = id;
        this.productName = productName;
        this.createdBy = createdBy;
        this.createdOn = createdOn;
        this.modifiedBy = modifiedBy;
        this.modifiedOn = modifiedOn;
    }

    public Integer getId() {
        return id;
    }

    public String getProductName() {
        return productName;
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

    public LocalDateTime getModifiedOn() {
        return modifiedOn;
    }
}