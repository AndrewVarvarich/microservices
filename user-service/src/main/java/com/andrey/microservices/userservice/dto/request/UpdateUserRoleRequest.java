package com.andrey.microservices.userservice.dto.request;

import com.andrey.microservices.userservice.model.UserRole;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UpdateUserRoleRequest {

    @NotNull(message = "Role is required")
    private UserRole role;
}