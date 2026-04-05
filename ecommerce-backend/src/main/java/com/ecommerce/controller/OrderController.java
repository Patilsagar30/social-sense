package com.ecommerce.controller;

import com.ecommerce.dto.ApiResponse;
import com.ecommerce.dto.CreateOrderRequest;
import com.ecommerce.dto.OrderDTO;
import com.ecommerce.model.OrderStatus;
import com.ecommerce.model.User;
import com.ecommerce.service.AuthenticationService;
import com.ecommerce.service.OrderService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/orders")
@PreAuthorize("isAuthenticated()")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @Autowired
    private AuthenticationService authenticationService;

    @PostMapping
    public ResponseEntity<ApiResponse> createOrder(
            Authentication authentication,
            @Valid @RequestBody CreateOrderRequest request) {
        User user = authenticationService.getCurrentUser(authentication.getName());
        OrderDTO order = orderService.createOrder(user, request);
        return new ResponseEntity<>(
                new ApiResponse(true, "Order created successfully", order),
                HttpStatus.CREATED
        );
    }

    @GetMapping("/{orderId}")
    public ResponseEntity<ApiResponse> getOrder(
            Authentication authentication,
            @PathVariable Long orderId) {
        User user = authenticationService.getCurrentUser(authentication.getName());
        OrderDTO order = orderService.getOrderById(orderId, user);
        return new ResponseEntity<>(
                new ApiResponse(true, "Order retrieved successfully", order),
                HttpStatus.OK
        );
    }

    @GetMapping
    public ResponseEntity<ApiResponse> getUserOrders(Authentication authentication) {
        User user = authenticationService.getCurrentUser(authentication.getName());
        List<OrderDTO> orders = orderService.getUserOrders(user);
        return new ResponseEntity<>(
                new ApiResponse(true, "User orders retrieved successfully", orders),
                HttpStatus.OK
        );
    }

    @PutMapping("/{orderId}/status")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse> updateOrderStatus(
            @PathVariable Long orderId,
            @RequestParam OrderStatus status) {
        OrderDTO order = orderService.updateOrderStatus(orderId, status);
        return new ResponseEntity<>(
                new ApiResponse(true, "Order status updated successfully", order),
                HttpStatus.OK
        );
    }

    @GetMapping("/status/{status}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse> getOrdersByStatus(@PathVariable OrderStatus status) {
        List<OrderDTO> orders = orderService.getOrdersByStatus(status);
        return new ResponseEntity<>(
                new ApiResponse(true, "Orders retrieved successfully", orders),
                HttpStatus.OK
        );
    }
}
