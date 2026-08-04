package com.payflow.merchant_service.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class RegisterMerchantResponse {

    private String merchantId;

    private String apiKey;

    private String secretKey;

    private String message;
}