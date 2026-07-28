package com.payflow.merchant_service.dto.response;

import com.payflow.merchant_service.enums.MerchantStatus;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class MerchantValidationResponse {

    private String merchantId;

    private String businessName;

    private MerchantStatus status;

    private boolean active;

}