package com.payflow.payment_service.dto.response;

import java.math.BigDecimal;

import com.payflow.payment_service.enums.PaymentStatus;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CreatePaymentResponse {

    private String paymentId;

    private String orderId;

    private BigDecimal amount;

    private PaymentStatus status;

    private String message;

}