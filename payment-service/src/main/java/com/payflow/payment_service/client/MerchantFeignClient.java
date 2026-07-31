package com.payflow.payment_service.client;

import com.payflow.payment_service.dto.response.MerchantValidationResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;

@FeignClient(
        name = "merchant-service",
        url = "${merchant.service.url}"
)
public interface MerchantFeignClient {

    @GetMapping("/internal/merchants/validate")
    MerchantValidationResponse validateMerchant(

            @RequestHeader("X-API-Key")
            String apiKey

    );

}