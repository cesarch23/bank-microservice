package com.choccata.microservices.product_microservice.dto;

import java.time.LocalDateTime;

import jakarta.validation.constraints.*;

import com.choccata.microservices.product_microservice.enums.ProductStatus;
import com.choccata.microservices.product_microservice.enums.ProductType;
import com.choccata.microservices.product_microservice.validation.annotation.ValidSecurePin;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ProductRequest {
    @NotNull(message = "El tipo de producto es obligatorio")
    private ProductType productType;

    @NotBlank(message = "El nombre del producto es obligatorio")
    @Size(min = 3, max = 50, message = "El nombre del producto debe tener entre 3 y 50 caracteres")
    private String name;

    @NotBlank(message = "El número de tarjeta es obligatorio")
    @Pattern(
            regexp = "\\d{16}",
            message = "El número de tarjeta debe contener exactamente 16 dígitos"
    )
    private String cardNumber;

    @NotNull(message = "El CCV es obligatorio")
    @Min(value = 100, message = "El CCV debe tener 3 dígitos")
    @Max(value = 999, message = "El CCV debe tener 3 dígitos")
    private Integer ccv;

    @NotNull(message = "La fecha de expiración es obligatoria")
    @Future(message = "La fecha de expiración debe ser futura")
    private LocalDateTime expirationDate;

    @NotBlank(message = "El PIN es obligatorio")
    @Pattern(
            regexp = "\\d{4}",
            message = "El PIN debe contener exactamente 4 dígitos"
    )
    @ValidSecurePin(message = "El pin no puede ser secuancial y todos los digitos deben ser distintos")
    private String pin;

    @NotNull(message = "Debe indicar si permite compras por internet")
    private Boolean onlinePurchasesEnabled;

    @NotNull(message = "Debe indicar si permite compras en el extranjero")
    private Boolean internationalPurchasesEnabled;

    @NotNull(message = "El estado del producto es obligatorio")
    private ProductStatus status;
}
