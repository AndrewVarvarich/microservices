package com.andrey.microservices.userservice.mapper;

import com.andrey.microservices.userservice.dto.request.UpdateUserRequest;
import com.andrey.microservices.userservice.dto.response.UserResponse;
import com.andrey.microservices.userservice.model.User;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring")
public interface UserMapper {

    UserResponse toUserResponse(User user);

    List<UserResponse> toResponseUserList (List<User> users);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntityFromDto(UpdateUserRequest dto, @MappingTarget User entity);

}
