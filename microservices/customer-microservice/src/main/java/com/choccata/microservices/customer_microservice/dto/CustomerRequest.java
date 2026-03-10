package com.choccata.microservices.customer_microservice.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;

import com.choccata.microservices.customer_microservice.enums.Gender;

import lombok.*;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CustomerRequest {
    @NotNull(message = "el nombre es requerido")
    private String name;
    @NotNull(message = "el apellido es requerido")
    private String lastname;
    @NotNull(message = "la dirección es requerido")
    private String address;
    @NotNull(message = "el género es requerido")
    private Gender gender;
    @NotNull(message = "el correo eletrónico es requerido")
    @Email (message = "el correo eletrónico no es válido ")
    private String mail;
    @NotNull(message = "el tipo de documento es requerido")
    private String documentType;//DNI,
    @NotNull(message = "el numero de documento es requerido")
    private String documentNumber;//DNI, CARNET EXTRANJERIA
    @NotNull(message = "la edad es requerido")
    private int age;
}
