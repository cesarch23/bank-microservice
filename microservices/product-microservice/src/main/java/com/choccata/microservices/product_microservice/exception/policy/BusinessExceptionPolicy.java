package com.choccata.microservices.product_microservice.exception.policy;
import org.springframework.http.HttpStatus;


public interface BusinessExceptionPolicy extends ExceptionPolicy {
    HttpStatus getHttpStatus();
}