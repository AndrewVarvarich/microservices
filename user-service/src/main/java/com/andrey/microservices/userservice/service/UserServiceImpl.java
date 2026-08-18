package com.andrey.microservices.userservice.service;

import com.andrey.microservices.events.UserCreated;
import com.andrey.microservices.userservice.dto.request.UpdateUserRequest;
import com.andrey.microservices.userservice.dto.request.UpdateUserRoleRequest;
import com.andrey.microservices.userservice.dto.response.UserResponse;
import com.andrey.microservices.userservice.exception.NotFoundException;
import com.andrey.microservices.userservice.exception.BadRequestException;
import com.andrey.microservices.userservice.mapper.UserMapper;
import com.andrey.microservices.userservice.model.User;
import com.andrey.microservices.userservice.model.UserRole;
import com.andrey.microservices.userservice.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserServiceImpl implements UserService{

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Override
    public List<UserResponse> getAllUsers() {
        List<User> users = userRepository.findAll();
        return userMapper.toResponseUserList(users);
    }

    @Override
    public UserResponse getUserByEmail(String email) {
        User existUser = userRepository.findByEmail(email).orElseThrow(() -> new NotFoundException(String.format(
                "User with email: %s is not found", email)
        ));
        return userMapper.toUserResponse(existUser);
    }

    @Override
    public UserResponse getUserById(UUID uuid) {
        User existUser = userRepository.findById(uuid).orElseThrow(() -> new NotFoundException(
                String.format("User with id: %s is not found", uuid)
        ));
        return userMapper.toUserResponse(existUser);
    }

    @Override
    public UserResponse updateUser(UUID uuid, UpdateUserRequest updateUser) {
        User existUser = userRepository.findById(uuid).orElseThrow(() -> new NotFoundException(
                String.format("User with id: %s is not found", uuid)
        ));

        if (updateUser.getEmail() != null &&
                userRepository.existsByEmailAndIdNot(updateUser.getEmail(), uuid)) {
            throw new BadRequestException("Email is already in use");
        }

        userMapper.updateEntityFromDto(updateUser, existUser);


        User savedUser = userRepository.save(existUser);

        log.info("Updated user with id: {}", uuid);

        return userMapper.toUserResponse(savedUser);
    }

    @Override
    public UserResponse updateUserRole(UUID id, UpdateUserRoleRequest roleUpdate) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException(
                        "User with id: " + id + " is not found"
                ));

        user.setUserRole(roleUpdate.getRole());

        User savedUser = userRepository.save(user);

        return userMapper.toUserResponse(savedUser);
    }

    @Override
    @Transactional
    public void createFromEvent(UserCreated event) {

        UUID userId = UUID.fromString(event.getUserId().toString());
        String email = event.getEmail().toString();

        if (userRepository.existsById(userId)) {
            log.info("User {} already exists, skipping UserCreated event", userId);
            return;
        }

        User user = User.builder()
                .id(userId)
                .email(email)
                .userRole(UserRole.USER)
                .build();

        userRepository.save(user);

        log.info("Created user from Kafka event: {}", userId);
    }

    @Override
    public void deleteUser(UUID uuid) {
        User existUser = userRepository.findById(uuid).orElseThrow(() -> new NotFoundException(String.format("User " +
                "with id: %s is not found", uuid)));

        userRepository.delete(existUser);

        log.info("Deleted user: {}", uuid);
    }
}
