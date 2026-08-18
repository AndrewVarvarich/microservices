package com.andrey.microservices.authservice.service;

import com.andrey.microservices.authservice.model.AuthUser;

public interface JwtService {

    String generateAccessToken(AuthUser user);

}
