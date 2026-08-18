package com.andrey.microservices.authservice.controller;

import com.andrey.microservices.authservice.dto.request.LoginRequest;
import com.andrey.microservices.authservice.dto.request.RefreshTokenRequest;
import com.andrey.microservices.authservice.dto.request.RegistrationRequest;
import com.andrey.microservices.authservice.dto.response.LoginResponse;
import com.andrey.microservices.authservice.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
@Slf4j
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public LoginResponse getAuthenticationUser(
            @Valid @RequestBody LoginRequest request) {

        log.info("Request to login user");

        return authService.login(request);
    }

    @PostMapping("/refresh")
    public LoginResponse refreshToken(@Valid @RequestBody RefreshTokenRequest request) {
        log.info("Request to refresh token");

        return authService.refresh(request.getRefreshToken());
    }

    @PostMapping("/logout")
    public void logout(@Valid @RequestBody RefreshTokenRequest request) {

        log.info("Request to logout");

        authService.logout(request.getRefreshToken());
    }

    @PostMapping("/registration")
    public void registration(@Valid @RequestBody RegistrationRequest request) {

        log.info("Request to registration");

        authService.registration(request);
    }
}
