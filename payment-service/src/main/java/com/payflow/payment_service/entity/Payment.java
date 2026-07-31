package com.payflow.payment_service.entity;

import java.math.BigDecimal;
import java.util.UUID;

import com.payflow.payment_service.enums.PaymentMethod;
import com.payflow.payment_service.enums.PaymentStatus;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "payments")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Payment extends BaseEntity {

    @Id
    @Column(length = 36)
    private String paymentId;

    @Column(nullable = false)
    private String merchantId;

    @Column(nullable = false, unique = true)
    private String orderId;

    @Column(nullable = false)
    private BigDecimal amount;

    @Column(nullable = false)
    private String currency;

    @Enumerated(EnumType.STRING)
    private PaymentMethod paymentMethod;

    @Enumerated(EnumType.STRING)
    private PaymentStatus status;

    @Column(unique = true)
    private String idempotencyKey;

    private String description;

    @PrePersist
    public void generateId() {

        if (paymentId == null) {
            paymentId = UUID.randomUUID().toString();
        }

    }

}