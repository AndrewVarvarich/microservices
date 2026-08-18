package com.andrey.microservices.authservice.service;

import com.andrey.microservices.authservice.dto.request.LoginRequest;
import com.andrey.microservices.authservice.dto.request.RegistrationRequest;
import com.andrey.microservices.authservice.dto.response.LoginResponse;

public interface AuthService {

    LoginResponse login(LoginRequest request);

    LoginResponse refresh(String refreshToken);

    void logout (String refreshToken);

    void registration(RegistrationRequest request);
}
