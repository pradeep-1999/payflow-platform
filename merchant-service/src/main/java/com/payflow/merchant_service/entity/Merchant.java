package com.payflow.merchant_service.entity;

import com.payflow.merchant_service.enums.MerchantStatus;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "merchants")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Merchant extends BaseEntity {

    @Id
    @Column(length = 36)
    private String merchantId;

    @Column(nullable = false)
    private String businessName;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false, unique = true)
    private String mobile;

    @Column(nullable = false, unique = true)
    private String apiKey;

    @Column(nullable = false)
    private String secretKey;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private MerchantStatus status;

    @PrePersist
    public void generateId() {

        if (merchantId == null) {
            merchantId = java.util.UUID.randomUUID().toString();
        }

    }

}