package com.payflow.merchant_service.service.serviceImpl;

import org.springframework.stereotype.Service;

import com.payflow.merchant_service.dto.request.RegisterMerchantRequest;
import com.payflow.merchant_service.dto.request.UpdateMerchantRequest;
import com.payflow.merchant_service.dto.response.MerchantResponse;
import com.payflow.merchant_service.dto.response.MerchantValidationResponse;
import com.payflow.merchant_service.dto.response.RegisterMerchantResponse;
import com.payflow.merchant_service.entity.Merchant;
import com.payflow.merchant_service.enums.MerchantStatus;
import com.payflow.merchant_service.exception.ResourceAlreadyExistsException;
import com.payflow.merchant_service.exception.ResourceNotFoundException;
import com.payflow.merchant_service.repository.MerchantRepository;
import com.payflow.merchant_service.service.interfaces.MerchantService;
import com.payflow.merchant_service.util.KeyGeneratorUtil;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MerchantServiceImpl implements MerchantService {

    private final MerchantRepository repository;

    @Override
    public RegisterMerchantResponse register(RegisterMerchantRequest request) {

        if (repository.existsByEmail(request.getEmail())) {
            throw new ResourceAlreadyExistsException("Email already registered");
        }

        if (repository.existsByMobile(request.getMobile())) {
            throw new ResourceAlreadyExistsException("Mobile already registered");
        }

        Merchant merchant = Merchant.builder()
                .merchantId(KeyGeneratorUtil.generateMerchantId())
                .businessName(request.getBusinessName())
                .email(request.getEmail())
                .mobile(request.getMobile())
                .apiKey(KeyGeneratorUtil.generateApiKey())
                .secretKey(KeyGeneratorUtil.generateSecretKey())
                .status(MerchantStatus.ACTIVE)
                .build();

        repository.save(merchant);

        return RegisterMerchantResponse.builder()
                .merchantId(merchant.getMerchantId())
                .apiKey(merchant.getApiKey())
                .secretKey(merchant.getSecretKey())
                .message("Merchant registered successfully")
                .build();
    }

    @Override
    public MerchantResponse getMerchant(String merchantId) {

        Merchant merchant = repository.findById(merchantId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Merchant not found"));

        return MerchantResponse.builder()
                .merchantId(merchant.getMerchantId())
                .businessName(merchant.getBusinessName())
                .email(merchant.getEmail())
                .mobile(merchant.getMobile())
                .status(merchant.getStatus())
                .build();
    }
    
    @Override
    public Merchant findByApiKey(String apiKey) {

        return repository.findByApiKey(apiKey)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Invalid API Key"));

    }
    
    @Override
    public MerchantResponse updateMerchant(
            String merchantId,
            UpdateMerchantRequest request){

        Merchant merchant = repository.findById(merchantId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Merchant not found"));

        merchant.setBusinessName(request.getBusinessName());
        merchant.setEmail(request.getEmail());
        merchant.setMobile(request.getMobile());

        repository.save(merchant);

        return MerchantResponse.builder()
                .merchantId(merchant.getMerchantId())
                .businessName(merchant.getBusinessName())
                .email(merchant.getEmail())
                .mobile(merchant.getMobile())
                .status(merchant.getStatus())
                .build();
    }

    @Override
    public void deactivateMerchant(String merchantId){

        Merchant merchant = repository.findById(merchantId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Merchant not found"));

        merchant.setStatus(MerchantStatus.INACTIVE);

        repository.save(merchant);
    }

    @Override
    public void activateMerchant(String merchantId){

        Merchant merchant = repository.findById(merchantId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Merchant not found"));

        merchant.setStatus(MerchantStatus.ACTIVE);

        repository.save(merchant);
    }

    @Override
    public String rotateSecretKey(String merchantId){

        Merchant merchant = repository.findById(merchantId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Merchant not found"));

        String newSecret = KeyGeneratorUtil.generateSecretKey();

        merchant.setSecretKey(newSecret);

        repository.save(merchant);

        return newSecret;
    }
    
    @Override
    public MerchantValidationResponse validateMerchant(String apiKey) {

        Merchant merchant = repository.findByApiKey(apiKey)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Invalid API Key"));

        return MerchantValidationResponse.builder()
                .merchantId(merchant.getMerchantId())
                .businessName(merchant.getBusinessName())
                .status(merchant.getStatus())
                .active(merchant.getStatus() == MerchantStatus.ACTIVE)
                .build();
    }
}