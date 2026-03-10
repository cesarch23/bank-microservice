package com.choccata.microservices.account_microservice.dto;


import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.Builder;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CustomerPortfolioResponse {

    private CustomerResponse customer;
    private List<AccountResponse> accountsResponse;
 
}   
