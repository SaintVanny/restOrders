package com.vanna.restorders.dto.users;

import com.vanna.restorders.entity.enm.UserRole;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserResponse {
    
    private UUID id;

    private String username;

    private UserRole role;

}