package com.payflow.merchant_service.controller;

import com.payflow.merchant_service.dto.response.MerchantValidationResponse;
import com.payflow.merchant_service.service.interfaces.MerchantService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/internal/merchants")
@RequiredArgsConstructor
public class MerchantInternalController {

    private final MerchantService merchantService;

    @GetMapping("/validate")
    public MerchantValidationResponse validateMerchant(
            @RequestHeader("X-API-Key") String apiKey) {

        return merchantService.validateMerchant(apiKey);
    }

}