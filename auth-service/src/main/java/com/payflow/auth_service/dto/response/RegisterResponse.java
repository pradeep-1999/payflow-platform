package com.payflow.auth_service.dto.response;

import java.util.UUID;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class RegisterResponse {

    private String userId;

    private String message;

}