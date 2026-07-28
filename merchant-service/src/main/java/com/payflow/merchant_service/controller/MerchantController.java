package com.payflow.merchant_service.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.payflow.merchant_service.dto.request.RegisterMerchantRequest;
import com.payflow.merchant_service.dto.request.UpdateMerchantRequest;
import com.payflow.merchant_service.dto.response.ApiResponse;
import com.payflow.merchant_service.dto.response.MerchantResponse;
import com.payflow.merchant_service.dto.response.RegisterMerchantResponse;
import com.payflow.merchant_service.entity.Merchant;
import com.payflow.merchant_service.service.interfaces.MerchantService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/merchants")
@RequiredArgsConstructor
public class MerchantController {

    private final MerchantService merchantService;

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public RegisterMerchantResponse register(
            @Valid @RequestBody RegisterMerchantRequest request) {

        return merchantService.register(request);
    }
    
    @GetMapping("/{merchantId}")
    public MerchantResponse getMerchant(
            @PathVariable String merchantId) {

        return merchantService.getMerchant(merchantId);

    }
    
    @RestController
    @RequestMapping("/internal/merchants")
    @RequiredArgsConstructor
    public class MerchantInternalController {

        private final MerchantService merchantService;

        @GetMapping("/api-key/{apiKey}")
        public Merchant getMerchantByApiKey(
                @PathVariable String apiKey) {

            return merchantService.findByApiKey(apiKey);

        }

    }
    
    @PutMapping("/{merchantId}")
    public ApiResponse<MerchantResponse> updateMerchant(
            @PathVariable String merchantId,
            @Valid @RequestBody UpdateMerchantRequest request){

        return ApiResponse.<MerchantResponse>builder()
                .success(true)
                .message("Merchant updated successfully")
                .data(merchantService.updateMerchant(merchantId, request))
                .build();
    }

    @PatchMapping("/{merchantId}/activate")
    public ApiResponse<Void> activate(
            @PathVariable String merchantId){

        merchantService.activateMerchant(merchantId);

        return ApiResponse.<Void>builder()
                .success(true)
                .message("Merchant activated")
                .build();
    }

    @PatchMapping("/{merchantId}/deactivate")
    public ApiResponse<Void> deactivate(
            @PathVariable String merchantId){

        merchantService.deactivateMerchant(merchantId);

        return ApiResponse.<Void>builder()
                .success(true)
                .message("Merchant deactivated")
                .build();
    }

    @PostMapping("/{merchantId}/rotate-secret")
    public ApiResponse<String> rotateSecret(
            @PathVariable String merchantId){

        return ApiResponse.<String>builder()
                .success(true)
                .message("Secret rotated successfully")
                .data(merchantService.rotateSecretKey(merchantId))
                .build();
    }
}