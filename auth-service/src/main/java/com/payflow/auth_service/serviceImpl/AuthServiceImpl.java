package com.payflow.auth_service.serviceImpl;

import java.util.Set;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.payflow.auth_service.constants.RoleType;
import com.payflow.auth_service.dto.request.RegisterRequest;
import com.payflow.auth_service.dto.response.RegisterResponse;
import com.payflow.auth_service.entity.Role;
import com.payflow.auth_service.entity.User;
import com.payflow.auth_service.exception.EmailAlreadyExistsException;
import com.payflow.auth_service.exception.RoleNotFoundException;
import com.payflow.auth_service.repository.RoleRepository;
import com.payflow.auth_service.repository.UserRepository;
import com.payflow.auth_service.service.interfaces.AuthService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;

    private final RoleRepository roleRepository;

    private final PasswordEncoder passwordEncoder;

    @Override
    public RegisterResponse register(RegisterRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new EmailAlreadyExistsException(request.getEmail());
        }

        Role merchantRole = roleRepository.findByName(RoleType.ROLE_MERCHANT.name())
                .orElseThrow(() ->
                        new RoleNotFoundException(RoleType.ROLE_MERCHANT.name()));

        User user = User.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .enabled(true)
                .roles(Set.of(merchantRole))
                .build();

        userRepository.save(user);

        return RegisterResponse.builder()
                .userId(user.getId())
                .message("User registered successfully")
                .build();
    }
}