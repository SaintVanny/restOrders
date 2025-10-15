package com.vanna.restorders.service.impl;

import com.vanna.restorders.dto.orders.CreateOrderRequest;
import com.vanna.restorders.dto.orders.OrderResponse;
import com.vanna.restorders.dto.orders.UpdateOrderStatusRequest;
import com.vanna.restorders.entity.Order;
import com.vanna.restorders.entity.User;
import com.vanna.restorders.entity.enm.OrderStatus;
import com.vanna.restorders.entity.enm.UserRole;
import com.vanna.restorders.exception.RestOrdersException;
import com.vanna.restorders.mapper.OrderMapper;
import com.vanna.restorders.repository.OrderRepository;
import com.vanna.restorders.service.OrderService;
import com.vanna.restorders.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;


@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final UserService userService;
    private final OrderMapper orderMapper;

    @Override
    @Transactional
    public OrderResponse createOrder(CreateOrderRequest request) {
        User currentUser = userService.getCurrentAuthenticatedUser();

        Order order = new Order();
        order.setUser(currentUser);
        order.setDescription(request.getDescription());
        order.setStatus(OrderStatus.CREATED);

        Order savedOrder = orderRepository.save(order);
        return orderMapper.toResponse(savedOrder);
    }

    @Override
    @Transactional(readOnly = true)
    public List<OrderResponse> getCurrentUserOrders() {
        User currentUser = userService.getCurrentAuthenticatedUser();

        List<Order> orders = orderRepository.findByUserId(currentUser.getId());
        return orderMapper.toResponseList(orders);
    }


    @Override
    @Transactional(readOnly = true)
    public List<OrderResponse> getAllOrders() {
        List<Order> orders = orderRepository.findAll();
        return orderMapper.toResponseList(orders);
    }

    @Override
    @Transactional
    public OrderResponse updateOrderStatus(UUID orderId, UpdateOrderStatusRequest request) {
        Order order = findOrderById(orderId);
        order.setStatus(request.getStatus());

        Order updatedOrder = orderRepository.save(order);
        return orderMapper.toResponse(updatedOrder);
    }

    @Override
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


    /**
     * Поиск заказа по ID
     * @param orderId идентификатор заказа
     * @return найденный заказ
     * @throws RestOrdersException если заказ не найден
     */
    private Order findOrderById(UUID orderId) {
        return orderRepository.findById(orderId)
                .orElseThrow(() -> new RestOrdersException(HttpStatus.NOT_FOUND, "Order not found with id: " + orderId));
    }

    /**
     * Проверка, является ли пользователь владельцем заказа
     * @param order заказ
     * @param user пользователь
     * @return true, если пользователь - владелец заказа
     */
    private boolean isOrderOwner(Order order, User user) {
        return order.getUser().getId().equals(user.getId());
    }

    /**
     * Проверка, является ли пользователь администратором
     * @param user пользователь
     * @return true, если пользователь имеет роль ADMIN
     */
    private boolean isAdmin(User user) {
        return user.getRole() == UserRole.ADMIN;
    }
}
