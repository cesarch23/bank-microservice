package com.choccata.microservices.account_microservice.dto;

import java.util.UUID;

import com.choccata.microservices.account_microservice.enums.Gender;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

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