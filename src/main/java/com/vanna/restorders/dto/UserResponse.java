package com.vanna.restorders.dto;

import com.vanna.restorders.entity.enm.UserRole;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

/**
 * DTO для информации о пользователе
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserResponse {
    
    private UUID id;
    
    private String username;
    
    private UserRole role;
}