package com.vanna.restorders.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO для запроса регистрации нового пользователя
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class RegisterRequest {

    
    @NotBlank(message = "Username is required")//todo
    @Size(min = 3, max = 255, message = "Username must be between 3 and 255 characters")
    private String username;

    
    @NotBlank(message = "Password is required")
    @Size(min = 6, max = 255, message = "Password must be at least 6 characters")
    private String password;
}