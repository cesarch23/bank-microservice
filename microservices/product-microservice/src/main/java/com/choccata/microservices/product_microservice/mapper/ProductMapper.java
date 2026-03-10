package com.choccata.microservices.product_microservice.mapper;

import org.springframework.stereotype.Component;

import com.choccata.microservices.product_microservice.dto.ProductRequest;
import com.choccata.microservices.product_microservice.dto.ProductResponse;
import com.choccata.microservices.product_microservice.entity.Product;

@Component
public class ProductMapper {

    public Product toEntity(ProductRequest productRequest){
        return Product.builder()
                .productType(productRequest.getProductType())
                .name(productRequest.getName())
                .cardNumber(productRequest.getCardNumber())
                .expirationDate(productRequest.getExpirationDate())
                .onlinePurchasesEnabled(productRequest.getOnlinePurchasesEnabled())
                .internationalPurchasesEnabled(productRequest.getInternationalPurchasesEnabled())
                .status(productRequest.getStatus())
                .build();
    }
    public ProductResponse toDto(Product product){
        return ProductResponse.builder()
                .id(product.getId())
                .productType(product.getProductType())
                .name(product.getName())
                .cardNumber(product.getCardNumber())
                .ccv(product.getCcv())
                .expirationDate(product.getExpirationDate())
                .pin(product.getPin())
                .onlinePurchasesEnabled(product.getOnlinePurchasesEnabled())
                .internationalPurchasesEnabled(product.getInternationalPurchasesEnabled())
                .status(product.getStatus())
                .build();
    }

}
