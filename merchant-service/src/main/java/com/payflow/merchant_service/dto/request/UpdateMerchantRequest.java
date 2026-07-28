package com.payflow.merchant_service.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class UpdateMerchantRequest {

    @NotBlank
    private String businessName;

    @Email
    private String email;

    @Pattern(regexp = "^[6-9]\\d{9}$")
    private String mobile;

}