package com.vanna.restorders.service;

import com.vanna.restorders.dto.orders.CreateOrderRequest;
import com.vanna.restorders.dto.orders.OrderResponse;
import com.vanna.restorders.dto.orders.UpdateOrderStatusRequest;

import java.util.List;
import java.util.UUID;

public interface OrderService {

    OrderResponse createOrder(CreateOrderRequest request);

    List<OrderResponse> getCurrentUserOrders();

    List<OrderResponse> getAllOrders();

    OrderResponse updateOrderStatus(UUID orderId, UpdateOrderStatusRequest request);

    String deleteOrder(UUID orderId);
}
