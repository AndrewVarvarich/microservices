package com.andrey.microservices.userservice.service;

import com.andrey.microservices.userservice.dto.request.CreateUserRequest;
import com.andrey.microservices.userservice.dto.request.UpdateUserRequest;
import com.andrey.microservices.userservice.dto.request.UpdateUserRoleRequest;
import com.andrey.microservices.userservice.dto.response.UserResponse;

import java.util.List;
import java.util.UUID;

public interface UserService {

    UserResponse createUser(CreateUserRequest newUser);

    List<UserResponse> getAllUsers();

    UserResponse getUserByEmail(String email);

    UserResponse getUserById(UUID id);

    UserResponse updateUser(UUID uuid, UpdateUserRequest updateUser);

    public UserResponse updateUserRole(UUID id, UpdateUserRoleRequest roleUpdate);

    void deleteUser(UUID uuid);
}
