package com.vanna.restorders.mapper;

import com.vanna.restorders.dto.users.UserResponse;
import com.vanna.restorders.entity.User;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface UserMapper {

    UserResponse toResponse(User user);

    List<UserResponse> toResponseList(List<User> users);
}
