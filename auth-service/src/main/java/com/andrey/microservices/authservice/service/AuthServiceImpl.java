package com.andrey.microservices.authservice.service;

import com.andrey.microservices.authservice.dto.request.LoginRequest;
import com.andrey.microservices.authservice.dto.request.RegistrationRequest;
import com.andrey.microservices.authservice.dto.response.LoginResponse;
import com.andrey.microservices.authservice.exception.BadRequestException;
import com.andrey.microservices.authservice.model.AuthUser;
import com.andrey.microservices.authservice.model.RefreshToken;
import com.andrey.microservices.authservice.model.UserRole;
import com.andrey.microservices.authservice.outbox.OutboxService;
import com.andrey.microservices.authservice.repository.AuthUserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthServiceImpl implements AuthService{

    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final RefreshTokenService refreshTokenService;
    private final AuthUserRepository authUserRepository;
    private final OutboxService outboxService;


    @Override
    public LoginResponse login(LoginRequest request) {

        AuthUser user = authUserRepository.findByEmail(request.getEmail()).orElseThrow(
                () -> new BadCredentialsException("Invalid email or password")
        );

        if (!passwordEncoder.matches(request.getPassword(), user.getPasswordHash())) {
            throw new BadCredentialsException("Invalid email or password");
        }

        String accessToken = jwtService.generateAccessToken(user);
        RefreshToken newRefreshToken = refreshTokenService.createRefreshToken(user.getUserId());

        return new LoginResponse(accessToken, newRefreshToken.getToken());
    }

    @Override
    public LoginResponse refresh(String refreshToken) {

        RefreshToken newRefreshToken = refreshTokenService.rotateToken(refreshToken);

        AuthUser user = authUserRepository.findById(newRefreshToken.getUserId())
                .orElseThrow(() ->
                        new BadCredentialsException("User not found")
                );

        String accessToken = jwtService.generateAccessToken(user);

        return new LoginResponse(
                accessToken,
                newRefreshToken.getToken()
        );
    }

    @Override
    @Transactional
    public void registration(RegistrationRequest request) {

        if (authUserRepository.existsByEmail(request.getEmail())) {
            throw new BadRequestException("Email is already registered");
        }

        UUID userId = UUID.randomUUID();

        AuthUser authUser = AuthUser.builder()
                .userId(userId)
                .email(request.getEmail())
                .passwordHash(passwordEncoder.encode(request.getPassword()))
                .userRole(UserRole.USER)
                .build();

        authUserRepository.save(authUser);

        outboxService.saveUserCreatedEvent(userId, request.getEmail());

        log.info("Registered user with id: {}", userId);
    }

    @Override
    public void logout(String refreshToken) {
        refreshTokenService.revokeToken(refreshToken);
    }
}
