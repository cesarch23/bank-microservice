package com.choccata.microservices.customer_microservice.exception.policy;

import org.springframework.http.HttpStatus;


public interface BusinessExceptionPolicy extends ExceptionPolicy{
    HttpStatus getHttpStatus();
}