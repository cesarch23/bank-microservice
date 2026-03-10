package com.choccata.microservices.product_microservice.exception.policy;

public interface ExceptionPolicy {
    String getCode();
    String getMessage();
}
