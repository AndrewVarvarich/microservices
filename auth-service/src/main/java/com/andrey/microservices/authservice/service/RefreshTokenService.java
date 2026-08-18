package com.andrey.microservices.authservice.service;

import com.andrey.microservices.authservice.model.RefreshToken;

import java.util.UUID;

public interface RefreshTokenService {

    RefreshToken createRefreshToken(UUID userId);

    RefreshToken rotateToken(String token);

    void revokeToken(String token);

    boolean isExpired(RefreshToken token);

}
