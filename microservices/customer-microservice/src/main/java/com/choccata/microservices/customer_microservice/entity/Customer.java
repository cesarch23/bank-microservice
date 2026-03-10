package com.choccata.microservices.customer_microservice.entity;


import jakarta.persistence.*;

import com.choccata.microservices.customer_microservice.enums.Gender;

import lombok.*;

import java.util.UUID;

@Entity
@Table(name = "customers")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "customer_id")
    private UUID id;
    @Column(name = "customer_name",nullable = false, length = 50)
    private String name;
    @Column(name = "customer_lastname",nullable = false, length = 200)
    private String lastname;
    @Column(name = "customer_email",nullable = false, length = 52,unique=true)
    private String email;
    @Column(name = "customer_address",nullable = false, length = 140)
    private String address;
    @Enumerated(EnumType.STRING)
    @Column(name = "customer_gender",nullable = false, length = 1)
    private Gender gender;
    @Column(name = "customer_document_type",nullable = false, length = 18)
    private String documentType;//DNI, CARNET EXTRANJERIA
    @Column(name = "customer_document_number",nullable = false, unique = true, length = 9)
    private String documentNumber;//DNI, CARNET EXTRANJERIA
    @Column(name = "customer_document_age",nullable = false, length = 9)
    private int age;

}
