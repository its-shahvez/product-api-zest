package com.zest.product_api.controller;

import com.zest.product_api.dto.ProductRequest;
import com.zest.product_api.dto.ProductResponse;
import com.zest.product_api.entity.Product;
import com.zest.product_api.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.access.prepost.PreAuthorize;

/**
 * REST controller responsible for handling product related endpoints.
 * Follows versioned API structure as required in assignment.
 */
@RestController
@EnableMethodSecurity
@RequestMapping("/api/v1/products")
public class ProductController {

    private final ProductService productService;

    @Autowired
    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ProductResponse createProduct(@Valid @RequestBody ProductRequest request) {

        Product product = new Product(
                request.getProductName(),
                request.getCreatedBy()
        );

        Product saved = productService.createProduct(product);

        return mapToResponse(saved);
    }

    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    @GetMapping("/{id}")
    public ProductResponse getProduct(@PathVariable Integer id) {

        Product product = productService.getProductById(id);
        return mapToResponse(product);
    }

    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    @GetMapping
    public Page<ProductResponse> getAllProducts(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "id") String sortBy
    ) {
        return productService.getAllProducts(page, size, sortBy);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public ProductResponse updateProduct(
            @PathVariable Integer id,
            @Valid @RequestBody ProductRequest request) {

        Product product = new Product(
                request.getProductName(),
                request.getCreatedBy()
        );

        Product updated = productService.updateProduct(id, product);

        return mapToResponse(updated);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public void deleteProduct(@PathVariable Integer id) {
        productService.deleteProduct(id);
    }

    /**
     * Converts Product entity into ProductResponse DTO.
     */
    private ProductResponse mapToResponse(Product product) {
        return new ProductResponse(
                product.getId(),
                product.getProductName(),
                product.getCreatedBy(),
                product.getCreatedOn(),
                product.getModifiedBy(),
                product.getModifiedOn()
        );
    }
}