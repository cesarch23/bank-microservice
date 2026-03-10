package com.choccata.microservices.customer_microservice.controller;

import io.micrometer.common.lang.NonNull;

import java.util.UUID;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.choccata.microservices.customer_microservice.dto.CustomerRequest;
import com.choccata.microservices.customer_microservice.dto.CustomerResponse;
import com.choccata.microservices.customer_microservice.serviceImpl.CustomerServiceImpl;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;




@RestController
@RequestMapping("/api/v1/customers")
public class CustomerController {

    private final CustomerServiceImpl customerService;

    public CustomerController(CustomerServiceImpl customerService) {
        this.customerService = customerService;
    }

    @PostMapping
    public ResponseEntity<CustomerResponse> add(@Valid @RequestBody  CustomerRequest customerRequest){
        return ResponseEntity.ok(customerService.createCustomer(customerRequest));
    }
    
    @GetMapping("/{id}/exists")
    public ResponseEntity<Boolean> existsById(@NonNull @PathVariable UUID id){
        return ResponseEntity.ok(customerService.existsById(id));
    }
    @GetMapping("/{id}")
    public ResponseEntity<CustomerResponse> getById(@NonNull @PathVariable UUID id){
        return ResponseEntity.ok(customerService.getById(id));
    }

}
