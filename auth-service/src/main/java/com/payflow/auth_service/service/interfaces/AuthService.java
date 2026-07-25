package com.payflow.auth_service.service.interfaces;

import com.payflow.auth_service.dto.request.RegisterRequest;
import com.payflow.auth_service.dto.response.RegisterResponse;

public interface AuthService {

    RegisterResponse register(RegisterRequest request);

}