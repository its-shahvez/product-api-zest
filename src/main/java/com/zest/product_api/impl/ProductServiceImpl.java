package com.zest.product_api.impl;

import com.zest.product_api.dto.ProductResponse;
import com.zest.product_api.entity.Product;
import com.zest.product_api.exception.ResourceNotFoundException;
import com.zest.product_api.repository.ProductRepository;
import com.zest.product_api.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.*;

/**
 * Contains business logic related to product operations.
 */
@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    @Autowired
    public ProductServiceImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public Product createProduct(Product product) {
        return productRepository.save(product);
    }

    @Override
    public Product getProductById(Integer id) {
        return productRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Product not found with id: " + id));
    }

    @Override
    public Page<Product> getAllProducts(Pageable pageable) {
        return null;
    }

    @Override
    public Page<ProductResponse> getAllProducts(int page, int size, String sortBy) {

        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));

        Page<Product> products = productRepository.findAll(pageable);

        return products.map(product ->
                new ProductResponse(
                        product.getId(),
                        product.getProductName(),
                        product.getCreatedBy(),
                        product.getCreatedOn(),
                        product.getModifiedBy(),
                        product.getModifiedOn()
                )
        );
    }

    @Override
    public Product updateProduct(Integer id, Product updatedProduct) {

        Product existing = getProductById(id);

        existing.setProductName(updatedProduct.getProductName());
        existing.setModifiedBy("system");

        return productRepository.save(existing);
    }

    @Override
    public void deleteProduct(Integer id) {
        Product existing = getProductById(id);
        productRepository.delete(existing);
    }
}