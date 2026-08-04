package com.payflow.payment_service.dto.request;

import com.payflow.payment_service.enums.PaymentStatus;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UpdateStatusRequest {

    @NotNull
    private PaymentStatus status;

}