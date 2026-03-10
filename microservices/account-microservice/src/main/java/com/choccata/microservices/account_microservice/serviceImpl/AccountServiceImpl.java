package com.choccata.microservices.account_microservice.serviceImpl;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import jakarta.transaction.Transactional;

import org.springframework.stereotype.Service;

import com.choccata.microservices.account_microservice.client.CustomerClient;
import com.choccata.microservices.account_microservice.client.ProductClient;
import com.choccata.microservices.account_microservice.dto.AccountRequest;
import com.choccata.microservices.account_microservice.dto.AccountResponse;
import com.choccata.microservices.account_microservice.dto.CustomerPortfolioResponse;
import com.choccata.microservices.account_microservice.dto.CustomerResponse;
import com.choccata.microservices.account_microservice.entity.Account;
import com.choccata.microservices.account_microservice.exception.BusinessException;
import com.choccata.microservices.account_microservice.exception.enums.BusinessExceptionReason;
import com.choccata.microservices.account_microservice.mapper.AccountMapper;
import com.choccata.microservices.account_microservice.repository.AccountRepository;
import com.choccata.microservices.account_microservice.service.AccountService;

@Service
public class AccountServiceImpl implements AccountService {
    private final AccountMapper accountMapper;
    private final AccountRepository accountRepository;
    private final ProductClient productClient;
    private final CustomerClient customerClient;
     

    public AccountServiceImpl(AccountMapper accountMapper, AccountRepository accountRepository,
            ProductClient productClient, CustomerClient customerClient) {
        this.accountMapper = accountMapper;
        this.accountRepository = accountRepository;
        this.productClient = productClient;
        this.customerClient = customerClient;
    }

    @Override
    @Transactional
    public AccountResponse add(AccountRequest accountRequest) {

        if(!this.customerClient.existsById(accountRequest.getCustomerId()))
            throw new BusinessException(
                BusinessExceptionReason.ENTITY_NOT_FOUND,
                "El cliente con el id ".concat(accountRequest.getCustomerId().toString())
            );
        if(!this.productClient.existsById(accountRequest.getProductId()))
            throw new BusinessException(
                BusinessExceptionReason.ENTITY_NOT_FOUND,
                "El cliente con el id ".concat(accountRequest.getProductId().toString())
            );
        if(this.existsByCci(accountRequest.getCci()))
            throw new BusinessException(
                BusinessExceptionReason.ENTITY_EXITS,
                "La cuenta con el cci ".concat(accountRequest.getCci())
            );
        if(this.existsByAccountNumber(accountRequest.getAccountNumber()))
            throw new BusinessException(
                BusinessExceptionReason.ENTITY_EXITS,
                "La cuenta número ".concat(accountRequest.getAccountNumber())
            );
        //TODO- VALIDARA QUE UN NUMERO DE CUENTA NO ESTE ASOCIADO A VARIOS PRODUCTS, SOLO DBER PERTENECER A UN CLIENTE
        Account account = this.accountMapper.toEntity(accountRequest);
        return this.accountMapper.toDto(this.accountRepository.save( account ));
    }
    @Override
    public CustomerPortfolioResponse findAccountsListByCustomerId(UUID customerId) {

        //TODO VALIDAR CON CUSTOMER ID NO CORRECTO RESPONDA EL ERROR
        
        CustomerResponse customer =  this.customerClient.getById(customerId);
        // Busca las Accounts por customerId
        List<Account> accounts = accountRepository.findAccountsListByCustomerId(customerId);
        
        // Mapea a DTOs
        return CustomerPortfolioResponse.builder()
        .customer(customer)
        .accountsResponse(
            accounts.stream()
            .map(account -> accountMapper.toDto(account))
            .toList() 
        ).build();
         
    }
    private boolean existsByCci( String cci ){
        return this.accountRepository.existsByCci(cci);
    }
     private boolean existsByAccountNumber( String accountNumber ){
        return this.accountRepository.existsByAccountNumber(accountNumber);
    }
}
