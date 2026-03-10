package com.choccata.microservices.product_microservice.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.choccata.microservices.product_microservice.entity.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product,UUID> {

    boolean existsByCardNumber(String cardNumber);
    boolean existsByCardNumberHash(String hash);

}

