package com.vanna.restorders.dto.orders;

import com.vanna.restorders.entity.enm.OrderStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderResponse {

    private UUID id;

    private UUID userId;

    private String username;

    private String description;

    private OrderStatus status;

    private LocalDateTime createdAt;
}