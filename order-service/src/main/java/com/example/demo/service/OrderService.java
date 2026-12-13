package com.example.demo.service;

import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import com.example.demo.model.Order;
import com.example.demo.model.User;

@Service
public class OrderService {

    private final RestClient userRestClient;

    private final Map<Long, Order> orders = Map.of(
        101L, new Order(101L, "Laptop", 55000, 1L),
        102L, new Order(102L, "Mobile", 25000, 2L),
        103L, new Order(103L, "Headphones", 2000, 3L)
    );

    public OrderService(RestClient userRestClient) {
        this.userRestClient = userRestClient;
    }

    public Map<String, Object> getOrderWithUser(Long orderId) {

        Order order = orders.get(orderId);

        if (order == null) {
            throw new OrderNotFoundException(
                "Order not found: " + orderId
            );
        }

        User user = userRestClient.get()
                .uri("/api/users/{id}", order.getUserId())
                .retrieve()
                .body(User.class);

        if (user == null) {
            throw new IllegalStateException(
                "User service returned an empty response"
            );
        }

        return Map.of(
            "order", order,
            "user", user
        );
    }
}
