package com.choccata.microservices.product_microservice.entity;

import java.time.LocalDateTime;
import java.util.UUID;

import jakarta.persistence.*;

import com.choccata.microservices.product_microservice.enums.ProductStatus;
import com.choccata.microservices.product_microservice.enums.ProductType;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "products")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "product_id")
    private UUID id;
    @Enumerated(EnumType.STRING)
    @Column(name = "product_type",length = 8,nullable = false)
    private ProductType productType; // DEBITO, CREDITO
    @Column(name = "product_name",length = 120,nullable = false)
    private String name; // CREDIMAS, LATAM PASS
    @Column(name = "product_card_number",nullable = false,unique = true)
    private String cardNumber; // encrypted
    @Column(name = "card_number_hash", unique = true, nullable = false)
    private String cardNumberHash;
    @Column(name = "product_ccv",nullable = false)
    private String ccv; // encrypted
    @Column(name = "product_expiration_date",nullable = false)
    private LocalDateTime expirationDate;
    @Column(name = "product_pin",nullable = false)
    private String pin;// encrypted
    @Column(name = "product_online_purchase_enabled",nullable = false)
    private Boolean onlinePurchasesEnabled;
    @Column(name = "product_international_purchase_enabled",nullable = false)
    private Boolean internationalPurchasesEnabled;
    @Column(name = "product_status",nullable = false)
    private ProductStatus status;
  

}
