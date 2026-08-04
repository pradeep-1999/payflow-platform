package com.payflow.payment_service.dto.response;

import lombok.Data;

@Data
public class MerchantValidationResponse {

    private String merchantId;

    private String businessName;

    private String status;

    private boolean active;

}