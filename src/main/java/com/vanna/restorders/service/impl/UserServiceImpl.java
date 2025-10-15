package com.vanna.restorders.service.impl;

import com.vanna.restorders.dto.users.UserResponse;
import com.vanna.restorders.entity.User;
import com.vanna.restorders.exception.RestOrdersException;
import com.vanna.restorders.mapper.UserMapper;
import com.vanna.restorders.repository.UserRepository;
import com.vanna.restorders.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Override
    public List<UserResponse> getAllUsers() {
        List<User> users = userRepository.findAll();
        return userMapper.toResponseList(users);
    }

    @Override
    @Transactional
    public String deleteUser(UUID id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RestOrdersException(HttpStatus.NOT_FOUND, "User not found with id: " + id));

        String username = user.getUsername();
        userRepository.deleteById(id);

        return "User '" + username + "' (ID: " + id + ") has been successfully deleted";
    }

    @Override
    public User getCurrentAuthenticatedUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();

        return userRepository.findByUsername(username)
                .orElseThrow(() -> new RestOrdersException(HttpStatus.NOT_FOUND, "User not found: " + username));
    }
}
