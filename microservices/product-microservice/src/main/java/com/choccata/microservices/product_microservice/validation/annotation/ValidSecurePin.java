package com.choccata.microservices.product_microservice.validation.annotation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import com.choccata.microservices.product_microservice.validation.validator.SecurePinValidator;

import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = SecurePinValidator.class)
@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidSecurePin {
    String message() default "PIN inseguro";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
