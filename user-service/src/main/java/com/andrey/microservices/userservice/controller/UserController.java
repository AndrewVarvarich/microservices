package com.andrey.microservices.userservice.controller;

import com.andrey.microservices.userservice.dto.request.CreateUserRequest;
import com.andrey.microservices.userservice.dto.request.UpdateUserRequest;
import com.andrey.microservices.userservice.dto.request.UpdateUserRoleRequest;
import com.andrey.microservices.userservice.dto.response.UserResponse;
import com.andrey.microservices.userservice.service.UserService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
@Slf4j
@Validated
public class UserController {

    private final UserService userService;

    @PostMapping
    public UserResponse registerUser(
            @Valid @RequestBody CreateUserRequest newUser) {

        log.info("Request to create user");

        return  userService.createUser(newUser);
    }

    @GetMapping
    public List<UserResponse> getAllUsers() {

        log.info("Request to get all users");

        return userService.getAllUsers();
    }

    @GetMapping("/{uuid}")
    public UserResponse getUserById(@PathVariable UUID uuid) {

        log.info("Request to get user with id: {}", uuid);

        return userService.getUserById(uuid);
    }

    @GetMapping("/by-email")
    public UserResponse getUserByEmail(
            @RequestParam
            @NotBlank(message = "Email is required")
            @Email(message = "Invalid email format")
            String email) {

        log.info("Request to get user with email: {}", email);

        return userService.getUserByEmail(email);
    }

    @PatchMapping("/{uuid}")
    public UserResponse updateUser(
            @PathVariable UUID uuid,
            @Valid @RequestBody UpdateUserRequest updateUser) {

        log.info("Request to update user with id: {}", uuid);

        return userService.updateUser(uuid, updateUser);
    }

    @PatchMapping("/{uuid}/role")
    public UserResponse updateUserRole(
            @PathVariable UUID uuid,
            @Valid @RequestBody UpdateUserRoleRequest request) {

        log.info("Request to update user role with id: {}", uuid);

        return userService.updateUserRole(uuid, request);
    }

    @DeleteMapping("/{uuid}")
    public void deleteUser(@PathVariable UUID uuid) {

        log.info("Request to delete user with id: {}", uuid);

        userService.deleteUser(uuid);
    }
}
