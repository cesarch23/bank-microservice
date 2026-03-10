package com.choccata.microservices.customer_microservice.service;

import java.util.UUID;

import com.choccata.microservices.customer_microservice.dto.CustomerRequest;
import com.choccata.microservices.customer_microservice.dto.CustomerResponse;


public interface CustomerService {
    CustomerResponse createCustomer(CustomerRequest customerRequest);
    CustomerResponse findByEmail(String email);
    CustomerResponse getById( UUID id);
    boolean existsById( UUID customerId);
}
