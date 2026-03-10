package com.choccata.microservices.account_microservice.exception.policy;

public interface ExceptionPolicy {
    String getCode();
    String getMessage();
}
