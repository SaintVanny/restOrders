package com.vanna.restorders.controller;

import com.vanna.restorders.dto.AuthResponse;
import com.vanna.restorders.dto.LoginRequest;
import com.vanna.restorders.dto.RegisterRequest;
import com.vanna.restorders.dto.UserResponse;
import com.vanna.restorders.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

/**
 * REST-контроллер для аутентификации и регистрации пользователей
 */
@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@Valid @RequestBody RegisterRequest request) {
        AuthResponse response = authService.register(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request) {
        AuthResponse response = authService.login(request);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/me")
    public ResponseEntity<UserResponse> getCurrentUser() {
//    public ResponseEntity<UserResponse> getCurrentUser(Authentication authentication) {
//        String token = (String) authentication.getCredentials();

        UserResponse response = authService.getCurrentUser();
//        UserResponse response = authService.getCurrentUser(token);
        return ResponseEntity.ok(response);
    }
}