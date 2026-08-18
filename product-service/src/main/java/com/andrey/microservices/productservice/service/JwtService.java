package com.andrey.microservices.productservice.service;

import java.util.UUID;

public interface JwtService {

    UUID extractUserId(String token);

    String extractRole(String token);

    boolean isValid(String token);
}
