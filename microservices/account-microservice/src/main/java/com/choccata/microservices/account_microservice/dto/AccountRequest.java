package com.choccata.microservices.account_microservice.dto;

import lombok.*;


import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

import com.choccata.microservices.account_microservice.enums.Status;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AccountRequest {
    //TODO VALIDATORS
    private String accountNumber;
    private String cci;
    private String name;
    private LocalDateTime openDate;
    private BigDecimal currentBalance;
    private Status status;
    private UUID customerId;
    private UUID productId;
}
