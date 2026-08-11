package com.andrey.microservices.userservice.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UpdateUserRequest {

    @Email(message = "Invalid email format")
    private String email;

    @Size(min = 8, max = 64, message = "Password must be between 8 and 64 characters")
    private String password;

}
