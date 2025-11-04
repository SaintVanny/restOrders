package com.vanna.restorders.service;

import com.vanna.restorders.dto.users.UserResponse;
import com.vanna.restorders.entity.User;

import java.util.List;
import java.util.UUID;

public interface UserService {

    List<UserResponse> getAllUsers();

    String deleteUser(UUID id);

    User getCurrentAuthenticatedUser();
}
