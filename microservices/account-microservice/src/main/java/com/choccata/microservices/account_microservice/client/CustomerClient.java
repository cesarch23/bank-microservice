package com.choccata.microservices.account_microservice.client;

import java.util.UUID;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.choccata.microservices.account_microservice.dto.CustomerResponse;

@FeignClient(name = "CUSTOMER-MICROSERVICE")
public interface CustomerClient {

    @GetMapping("/api/v1/customers/{id}/exists")
    Boolean existsById(@PathVariable("id") UUID customerId);
    @GetMapping("/api/v1/customers/{id}")
    CustomerResponse getById(@PathVariable("id") UUID customerId);
      
}
