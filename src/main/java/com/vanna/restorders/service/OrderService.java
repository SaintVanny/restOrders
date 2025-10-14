package com.vanna.restorders.service;

import com.vanna.restorders.dto.orders.CreateOrderRequest;
import com.vanna.restorders.dto.orders.OrderResponse;
import com.vanna.restorders.dto.orders.UpdateOrderStatusRequest;
import com.vanna.restorders.entity.Order;
import com.vanna.restorders.entity.User;
import com.vanna.restorders.entity.enm.OrderStatus;
import com.vanna.restorders.entity.enm.UserRole;
import com.vanna.restorders.exception.RestOrdersException;
import com.vanna.restorders.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;


@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final UserService userService;

    @Transactional
    public OrderResponse createOrder(CreateOrderRequest request) {
        User currentUser = userService.getCurrentAuthenticatedUser();

        Order order = new Order();
        order.setUser(currentUser);
        order.setDescription(request.getDescription());
        order.setStatus(OrderStatus.CREATED);

        Order savedOrder = orderRepository.save(order);
        return mapToOrderResponse(savedOrder);
    }

    @Transactional(readOnly = true)
    public List<OrderResponse> getCurrentUserOrders() {
        User currentUser = userService.getCurrentAuthenticatedUser();

        List<Order> orders = orderRepository.findByUserId(currentUser.getId());
        return orders.stream()
                .map(this::mapToOrderResponse)
                .collect(Collectors.toList());
    }


    @Transactional(readOnly = true)
    public List<OrderResponse> getAllOrders() {
        List<Order> orders = orderRepository.findAll();
        return orders.stream()
                .map(this::mapToOrderResponse)
                .collect(Collectors.toList());
    }

    @Transactional
    public OrderResponse updateOrderStatus(UUID orderId, UpdateOrderStatusRequest request) {
        Order order = findOrderById(orderId);
        order.setStatus(request.getStatus());

        Order updatedOrder = orderRepository.save(order);
        return mapToOrderResponse(updatedOrder);
    }

    @Transactional
    public String deleteOrder(UUID orderId) {
        Order order = findOrderById(orderId);
        User currentUser = userService.getCurrentAuthenticatedUser();

        if (!isOrderOwner(order, currentUser) && !isAdmin(currentUser)) {
            throw new RestOrdersException(HttpStatus.FORBIDDEN, "Access denied: You can only delete your own orders");
        }

        String orderDescription = order.getDescription();
        orderRepository.delete(order);

        return "Order '" + orderDescription + "' (ID: " + orderId + ") has been successfully deleted";
    }


    private Order findOrderById(UUID orderId) {
        return orderRepository.findById(orderId)
                .orElseThrow(() -> new RestOrdersException(HttpStatus.NOT_FOUND, "Order not found with id: " + orderId));
    }

    private boolean isOrderOwner(Order order, User user) {
        return order.getUser().getId().equals(user.getId());
    }

    private boolean isAdmin(User user) {
        return user.getRole() == UserRole.ADMIN;
    }


    private OrderResponse mapToOrderResponse(Order order) {
        return OrderResponse.builder()
                .id(order.getId())
                .userId(order.getUser().getId())
                .username(order.getUser().getUsername())
                .description(order.getDescription())
                .status(order.getStatus())
                .createdAt(order.getCreatedAt())
                .build();
    }
}