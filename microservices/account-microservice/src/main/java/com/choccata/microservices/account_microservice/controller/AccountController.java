package com.choccata.microservices.account_microservice.controller;


import java.util.List;
import java.util.UUID;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.choccata.microservices.account_microservice.dto.AccountRequest;
import com.choccata.microservices.account_microservice.dto.AccountResponse;
import com.choccata.microservices.account_microservice.dto.CustomerPortfolioResponse;
import com.choccata.microservices.account_microservice.service.AccountService;
import com.choccata.microservices.account_microservice.serviceImpl.AccountServiceImpl;

@RestController
@RequestMapping("/api/v1/accounts")
public class AccountController {

    private  final AccountServiceImpl accountService;


    public AccountController(AccountServiceImpl accountService) {
        this.accountService = accountService;
    }
    @PostMapping
    public ResponseEntity<AccountResponse> add(@Valid @RequestBody AccountRequest accountRequest){
            return ResponseEntity.ok(accountService.add(accountRequest));
    }
    @GetMapping("/customer/{customerId}")
    public ResponseEntity<CustomerPortfolioResponse> getAccountsByCustomer(@PathVariable UUID customerId) {
        CustomerPortfolioResponse portfolioResponse = accountService.findAccountsListByCustomerId(customerId);
        return ResponseEntity.ok(portfolioResponse);
    }

}
