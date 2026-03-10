package com.choccata.microservices.account_microservice.client;

import java.util.UUID;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.choccata.microservices.account_microservice.dto.ProductResponse;

@FeignClient(name = "PRODUCT-MICROSERVICE")
public interface ProductClient {
    @GetMapping("/api/v1/products/{id}")
    public ProductResponse getById(@PathVariable("id") UUID customerId);
    @GetMapping("/api/v1/products/{id}/exists")
    public Boolean existsById(@PathVariable("id") UUID customerId);
}
