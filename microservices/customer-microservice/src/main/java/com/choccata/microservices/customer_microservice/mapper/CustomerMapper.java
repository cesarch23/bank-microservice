package com.choccata.microservices.customer_microservice.mapper;

import org.springframework.stereotype.Component;

import com.choccata.microservices.customer_microservice.dto.CustomerRequest;
import com.choccata.microservices.customer_microservice.dto.CustomerResponse;
import com.choccata.microservices.customer_microservice.entity.Customer;

@Component
public class CustomerMapper {
    public Customer toEntity(CustomerRequest customerRequest){
        Customer build = Customer.builder()
                .name(customerRequest.getName())
                .email(customerRequest.getMail())
                .lastname(customerRequest.getLastname())
                .address(customerRequest.getAddress())
                .gender(customerRequest.getGender())
                .documentType(customerRequest.getDocumentType())
                .documentNumber(customerRequest.getDocumentNumber())
                .age(customerRequest.getAge()).build();
        return build;
    }
    public CustomerResponse toDto(Customer customer){
        return CustomerResponse.builder()
                .name(customer.getName())
                .id(customer.getId())
                .mail(customer.getEmail())
                .lastname(customer.getLastname())
                .address(customer.getAddress())
                .sex(customer.getGender())
                .documentType(customer.getDocumentType())
                .documentNumber(customer.getDocumentNumber())
                .years(customer.getAge())
                .build();
    }
}
