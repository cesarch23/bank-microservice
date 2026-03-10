package com.choccata.microservices.account_microservice.service;

import java.util.List;
import java.util.UUID;

import com.choccata.microservices.account_microservice.dto.AccountRequest;
import com.choccata.microservices.account_microservice.dto.AccountResponse;
import com.choccata.microservices.account_microservice.dto.CustomerPortfolioResponse;

public interface AccountService {
    AccountResponse add(AccountRequest accountRequest);
    CustomerPortfolioResponse findAccountsListByCustomerId(UUID customerId);
    
}
