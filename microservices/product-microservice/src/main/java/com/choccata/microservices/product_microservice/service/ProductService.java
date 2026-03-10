package com.choccata.microservices.product_microservice.service;

import java.util.UUID;

import com.choccata.microservices.product_microservice.dto.ProductRequest;
import com.choccata.microservices.product_microservice.dto.ProductResponse;

public interface ProductService {
    ProductResponse add(ProductRequest productRequest);
    ProductResponse getById(UUID productId);
    boolean existsById(UUID productId);
}
