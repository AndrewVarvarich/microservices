package com.andrey.microservices.userservice.exception;

public class BadRequestException extends RuntimeException{

    public BadRequestException(String massage) {
        super(massage);
    }
}
