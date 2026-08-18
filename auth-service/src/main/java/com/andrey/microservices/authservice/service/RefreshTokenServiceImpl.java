package com.andrey.microservices.authservice.service;

import com.andrey.microservices.authservice.model.RefreshToken;
import com.andrey.microservices.authservice.repository.RefreshTokenRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.security.SecureRandom;
import java.time.Instant;
import java.util.Base64;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class RefreshTokenServiceImpl implements RefreshTokenService{

    private final RefreshTokenRepository tokenRepository;
    private final SecureRandom secureRandom;

    @Value("${jwt.refresh-token-expiration}")
    private long expiration;

    @Override
    public RefreshToken createRefreshToken(UUID userId) {

        byte[] randomBytes = new byte[32];
        secureRandom.nextBytes(randomBytes);

        String token = Base64.getUrlEncoder().withoutPadding().encodeToString(randomBytes);

        RefreshToken refreshToken = RefreshToken.builder()
                .userId(userId)
                .token(token)
                .expiresAt(Instant.now().plusMillis(expiration))
                .createdAt(Instant.now())
                .revoked(false)
                .build();

        tokenRepository.save(refreshToken);

        log.info("Repository save RefreshToken");

        return refreshToken;
    }

    @Override
    @Transactional
    public RefreshToken rotateToken(String token) {

        RefreshToken existToken = tokenRepository.findByToken(token).orElseThrow(
                () -> new BadCredentialsException("Invalid refresh token")
        );

        if (existToken.isRevoked() || isExpired(existToken)) {
            throw new BadCredentialsException("Invalid refresh token");
        }

        existToken.setRevoked(true);
        tokenRepository.save(existToken);

        return createRefreshToken(existToken.getUserId());
    }

    @Override
    public void revokeToken(String token) {
        RefreshToken existToken = tokenRepository.findByToken(token).orElseThrow(
                () -> new BadCredentialsException("Invalid refresh token")
        );
        existToken.setRevoked(true);
        tokenRepository.save(existToken);
    }

    @Override
    public boolean isExpired(RefreshToken token) {
        return token.getExpiresAt().isBefore(Instant.now());
    }

}
