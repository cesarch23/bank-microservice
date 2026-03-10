package com.choccata.microservices.product_microservice.validation.validator;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import com.choccata.microservices.product_microservice.validation.annotation.ValidSecurePin;

public class SecurePinValidator implements ConstraintValidator<ValidSecurePin, String> {


    @Override
    public boolean isValid(String pin, ConstraintValidatorContext context) {
        if (pin == null || !pin.matches("\\d{4}")) {
            return false;
        }

        return !isSequential(pin) && !allDigitsEqual(pin);
    }
    private boolean isSequential(String pin) {

        int diff = Character.getNumericValue(pin.charAt(1)) -
                Character.getNumericValue(pin.charAt(0));

        // Solo interesa secuencia de +1 o -1

        if (diff != 1 && diff != -1) {
            return false;
        }
        // (pin[i] - pin[i-1]) = constante
        for (int i = 1; i < pin.length() - 1; i++) {
            int currentDiff = Character.getNumericValue(pin.charAt(i + 1)) -
                    Character.getNumericValue(pin.charAt(i));

            if (currentDiff != diff) {
                return false;
            }
        }

        return true;
    }

    private boolean allDigitsEqual(String pin) {
        return pin.chars().distinct().count() == 1;
    }
}
