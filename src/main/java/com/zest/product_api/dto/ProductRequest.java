package com.zest.product_api.dto;

import jakarta.validation.constraints.NotBlank;

/**
 * Represents incoming request data for creating or updating a product.
 */
public class ProductRequest {

    @NotBlank(message = "Product name is required")
    private String productName;

    @NotBlank(message = "Created by field is required")
    private String createdBy;

    public ProductRequest() {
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

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }
}