package com.andrey.microservices.productservice.exception;

public class NotFoundException extends RuntimeException{
    public NotFoundException(String massage) {
        super(massage);
    }
}
