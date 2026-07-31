package com.payflow.payment_service.dto.request;

import java.math.BigDecimal;

import com.payflow.payment_service.enums.PaymentMethod;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CreatePaymentRequest {

    @NotBlank
    private String orderId;

    @NotNull
    @DecimalMin("1.00")
    private BigDecimal amount;

    @NotBlank
    private String currency;

    @NotNull
    private PaymentMethod paymentMethod;

    private String description;

}