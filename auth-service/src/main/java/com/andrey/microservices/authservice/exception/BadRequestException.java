package com.andrey.microservices.authservice.exception;

public class BadRequestException extends RuntimeException{

    public BadRequestException(String massage) {
        super(massage);
    }
}