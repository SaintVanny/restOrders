package com.vanna.restorders.service;

import com.vanna.restorders.dto.users.UserResponse;
import com.vanna.restorders.entity.User;
import com.vanna.restorders.exception.RestOrdersException;
import com.vanna.restorders.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public List<UserResponse> getAllUsers() {
        return userRepository.findAll().stream()
                .map(this::mapToUserResponse)
                .collect(Collectors.toList());
    }

    @Transactional
    public String deleteUser(UUID id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RestOrdersException(HttpStatus.NOT_FOUND, "User not found with id: " + id));

        String username = user.getUsername();
        userRepository.deleteById(id);

        return "User '" + username + "' (ID: " + id + ") has been successfully deleted";
    }

    private UserResponse mapToUserResponse(User user) {
        return UserResponse.builder()
                .id(user.getId())
                .username(user.getUsername())
                .role(user.getRole())
                .build();
    }

    User getCurrentAuthenticatedUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();

        return userRepository.findByUsername(username)
                .orElseThrow(() -> new RestOrdersException(HttpStatus.NOT_FOUND, "User not found: " + username));
    }
}