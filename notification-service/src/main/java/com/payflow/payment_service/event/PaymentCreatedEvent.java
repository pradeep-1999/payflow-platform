package com.payflow.payment_service.event;

import java.math.BigDecimal;

import com.payflow.notification_service.enums.PaymentMethod;
import com.payflow.notification_service.enums.PaymentStatus;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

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