package com.choccata.microservices.product_microservice.controller;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.choccata.microservices.product_microservice.dto.ProductRequest;
import com.choccata.microservices.product_microservice.dto.ProductResponse;
import com.choccata.microservices.product_microservice.serviceImpl.ProductServiceImpl;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {
    private final ProductServiceImpl productService;

    public ProductController(ProductServiceImpl productService) {
        this.productService = productService;
    }

    @PostMapping
    public ResponseEntity<ProductResponse> add(@Valid @RequestBody ProductRequest productRequest){
        return ResponseEntity.ok(productService.add(productRequest));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductResponse> getById(@PathVariable UUID id){
        return ResponseEntity.ok(productService.getById(id));
    }
    @GetMapping("/{id}/exists")
    public ResponseEntity<Boolean> existsById(@PathVariable UUID id){
        return ResponseEntity.ok(productService.existsById(id));
    }
}
