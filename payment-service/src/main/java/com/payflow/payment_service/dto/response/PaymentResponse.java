package com.payflow.payment_service.dto.response;

import java.math.BigDecimal;

import com.payflow.payment_service.enums.PaymentMethod;
import com.payflow.payment_service.enums.PaymentStatus;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class PaymentResponse {

    private String paymentId;

    private String merchantId;

    private String orderId;

    private BigDecimal amount;

    private String currency;

    private PaymentMethod paymentMethod;

    private PaymentStatus status;

    private String description;

}