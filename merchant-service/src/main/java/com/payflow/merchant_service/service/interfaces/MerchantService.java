package com.payflow.merchant_service.service.interfaces;

import com.payflow.merchant_service.dto.request.RegisterMerchantRequest;
import com.payflow.merchant_service.dto.request.UpdateMerchantRequest;
import com.payflow.merchant_service.dto.response.MerchantResponse;
import com.payflow.merchant_service.dto.response.MerchantValidationResponse;
import com.payflow.merchant_service.dto.response.RegisterMerchantResponse;
import com.payflow.merchant_service.entity.Merchant;

public interface MerchantService {

    RegisterMerchantResponse register(RegisterMerchantRequest request);

    MerchantResponse getMerchant(String merchantId);
    
    Merchant findByApiKey(String apiKey);
    
    MerchantResponse updateMerchant(String merchantId,  UpdateMerchantRequest request);

    void deactivateMerchant(String merchantId);

    void activateMerchant(String merchantId);

    String rotateSecretKey(String merchantId);
    
    MerchantValidationResponse validateMerchant(String apiKey);
}