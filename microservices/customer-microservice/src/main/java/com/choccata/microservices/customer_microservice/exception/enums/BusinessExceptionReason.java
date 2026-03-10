package com.choccata.microservices.customer_microservice.exception.enums;

import org.springframework.http.HttpStatus;

import com.choccata.microservices.customer_microservice.exception.policy.BusinessExceptionPolicy;

public enum BusinessExceptionReason implements BusinessExceptionPolicy {


    CLIENT_WITH_EMAIL_EXITS("El cliente con el email %s ya existe", HttpStatus.CONFLICT),
    ENTITY_NOT_FOUND("%s, no existe",HttpStatus.NOT_FOUND),
    ENTITY_CONFICT("%s",HttpStatus.CONFLICT),
    ENTITY_EXITS("%s ya existe ",HttpStatus.CONFLICT);

    private final String code;
    private final String message;
    private final HttpStatus httpStatus;

    BusinessExceptionReason(String message, HttpStatus httpStatus) {
        this.code = BusinessExceptionReason.class.getSimpleName();
        this.message = message;
        this.httpStatus = httpStatus;
    }

    @Override
    public String getCode() {
        return code;
    }

    @Override
    public String getMessage() {
        return message;
    }

    @Override
    public HttpStatus getHttpStatus() {
        return httpStatus;
    }
}