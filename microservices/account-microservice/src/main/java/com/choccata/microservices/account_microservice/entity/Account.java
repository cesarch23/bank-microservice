package com.choccata.microservices.account_microservice.entity;

import jakarta.persistence.*;

import com.choccata.microservices.account_microservice.enums.Status;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "accounts")
@Getter
@Setter 
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Account {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "account_id")
    private UUID id;
    @Column(name = "account_number",nullable = false,unique=true,length = 23)
    private String accountNumber;
    @Column(name = "account_cci",nullable = false,unique=true,length = 23)
    private String cci;
    @Column(name = "account_name",nullable = false, length = 140)
    private String name;
    @Column(name = "account_open_date",nullable = false)
    private LocalDateTime openDate;
    @Column(name = "account_current_balance",nullable = false)
    private BigDecimal currentBalance; 
    @Column(name = "account_status",nullable = false)
    private Status status;
    @Column(name = "account_customer_id",nullable = false)
    private UUID customerId;
    @Column(name = "account_product_id",nullable = false)
    private UUID productId;


}
