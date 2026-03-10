package com.choccata.microservices.product_microservice.dto;

import java.time.LocalDateTime;
import java.util.UUID;

import com.choccata.microservices.product_microservice.enums.ProductStatus;
import com.choccata.microservices.product_microservice.enums.ProductType;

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
public class ProductResponse {
    private UUID id;
    private ProductType productType; // DEBITO, CREDITO
    private String name; // CREDIMAS, LATAM PASS
    private String cardNumber; // encrypted
    private String ccv; // encrypted
    private LocalDateTime expirationDate;
    private String pin;// encrypted
    private Boolean onlinePurchasesEnabled;
    private Boolean internationalPurchasesEnabled;
    private ProductStatus status;
}
