package com.choccata.microservices.account_microservice.mapper;

import org.springframework.stereotype.Component;

import com.choccata.microservices.account_microservice.dto.AccountRequest;
import com.choccata.microservices.account_microservice.dto.AccountResponse;
import com.choccata.microservices.account_microservice.entity.Account;

@Component
public class AccountMapper {

    public Account toEntity(AccountRequest accountRequest){
        return Account.builder()
                .accountNumber(accountRequest.getAccountNumber())
                .cci(accountRequest.getCci())
                .name(accountRequest.getName())
                .openDate(accountRequest.getOpenDate())
                .currentBalance(accountRequest.getCurrentBalance())
                .status(accountRequest.getStatus())
                .customerId(accountRequest.getCustomerId())
                .productId(accountRequest.getProductId())
                .build();
    }
    public AccountResponse toDto(Account account){
        return AccountResponse.builder()
                .accountNumber(account.getAccountNumber())
                .id(account.getId())
                .cci(account.getCci())
                .name(account.getName())
                .openDate(account.getOpenDate())
                .currentBalance(account.getCurrentBalance())
                .status(account.getStatus())
                .productId(account.getProductId())
                .customerId(account.getCustomerId())
                .build();
    }
}
