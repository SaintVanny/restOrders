package com.vanna.restorders.service;

import com.vanna.restorders.dto.users.AuthResponse;
import com.vanna.restorders.dto.users.LoginRequest;
import com.vanna.restorders.dto.users.RegisterRequest;
import com.vanna.restorders.dto.users.UserResponse;


public interface AuthService {

    AuthResponse register(RegisterRequest request);
    AuthResponse login(LoginRequest request);
    UserResponse getCurrentUser();
}
