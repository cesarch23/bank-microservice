package com.choccata.microservices.customer_microservice.exception.policy;

public interface ExceptionPolicy {
    String getCode();
    String getMessage();
}
