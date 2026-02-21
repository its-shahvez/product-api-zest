package com.zest.product_api.service;

import com.zest.product_api.dto.ProductResponse;
import com.zest.product_api.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ProductService {

    Product createProduct(Product product);

    Product getProductById(Integer id);

    Page<Product> getAllProducts(Pageable pageable);

    Product updateProduct(Integer id, Product product);

    void deleteProduct(Integer id);

    Page<ProductResponse> getAllProducts(int page, int size, String sortBy);
}