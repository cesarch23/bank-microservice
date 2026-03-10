package com.choccata.microservices.customer_microservice.dto;

import java.util.UUID;

import com.choccata.microservices.customer_microservice.enums.Gender;

import lombok.*;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CustomerResponse {
    private UUID id; 
    private String name;
    private String lastname;
    private String mail;
    private String address;
    private Gender sex;
    private String documentType;//DNI,
    private String documentNumber;//DNI, CARNET EXTRANJERIA
    private int years;
}
