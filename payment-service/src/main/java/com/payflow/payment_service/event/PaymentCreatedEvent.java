package com.payflow.payment_service.event;

import java.math.BigDecimal;

import com.payflow.payment_service.enums.PaymentMethod;
import com.payflow.payment_service.enums.PaymentStatus;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PaymentCreatedEvent {

    private String paymentId;

    private String merchantId;

    private String orderId;

    private BigDecimal amount;

    private String currency;

    private PaymentMethod paymentMethod;

    private PaymentStatus status;
}