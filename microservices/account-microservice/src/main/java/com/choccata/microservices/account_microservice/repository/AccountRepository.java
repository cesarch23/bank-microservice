package com.choccata.microservices.account_microservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.choccata.microservices.account_microservice.entity.Account;

import java.util.List;
import java.util.UUID;

@Repository
public interface AccountRepository extends JpaRepository<Account, UUID> {

    List<Account> findAccountsListByCustomerId(UUID customerId);
    boolean existsByCci(String cci);
    boolean existsByAccountNumber (String accounNumber);
}
