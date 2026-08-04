package com.payflow.merchant_service.dto.response;

import com.payflow.merchant_service.enums.MerchantStatus;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class MerchantResponse {

    private String merchantId;

    private String businessName;

    private String email;

    private String mobile;

    private MerchantStatus status;

}