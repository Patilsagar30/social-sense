package com.ecommerce.controller;

import com.ecommerce.dto.AddToCartRequest;
import com.ecommerce.dto.ApiResponse;
import com.ecommerce.dto.CartDTO;
import com.ecommerce.model.User;
import com.ecommerce.service.AuthenticationService;
import com.ecommerce.service.CartService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/api/cart")
@PreAuthorize("isAuthenticated()")
public class CartController {

    @Autowired
    private CartService cartService;

    @Autowired
    private AuthenticationService authenticationService;

    @GetMapping
    public ResponseEntity<ApiResponse> getCart(Authentication authentication) {
        User user = authenticationService.getCurrentUser(authentication.getName());
        CartDTO cart = cartService.getCart(user);
        return new ResponseEntity<>(
                new ApiResponse(true, "Cart retrieved successfully", cart),
                HttpStatus.OK
        );
    }

    @PostMapping("/add")
    public ResponseEntity<ApiResponse> addToCart(
            Authentication authentication,
            @Valid @RequestBody AddToCartRequest request) {
        User user = authenticationService.getCurrentUser(authentication.getName());
        CartDTO cart = cartService.addToCart(user, request);
        return new ResponseEntity<>(
                new ApiResponse(true, "Product added to cart successfully", cart),
                HttpStatus.OK
        );
    }

    @PutMapping("/items/{cartItemId}")
    public ResponseEntity<ApiResponse> updateCartItem(
            Authentication authentication,
            @PathVariable Long cartItemId,
            @RequestParam Long quantity) {
        User user = authenticationService.getCurrentUser(authentication.getName());
        CartDTO cart = cartService.updateCartItem(user, cartItemId, quantity);
        return new ResponseEntity<>(
                new ApiResponse(true, "Cart item updated successfully", cart),
                HttpStatus.OK
        );
    }

    @DeleteMapping("/items/{cartItemId}")
    public ResponseEntity<ApiResponse> removeFromCart(
            Authentication authentication,
            @PathVariable Long cartItemId) {
        User user = authenticationService.getCurrentUser(authentication.getName());
        CartDTO cart = cartService.removeFromCart(user, cartItemId);
        return new ResponseEntity<>(
                new ApiResponse(true, "Item removed from cart successfully", cart),
                HttpStatus.OK
        );
    }

    @DeleteMapping("/clear")
    public ResponseEntity<ApiResponse> clearCart(Authentication authentication) {
        User user = authenticationService.getCurrentUser(authentication.getName());
        cartService.clearCart(user);
        return new ResponseEntity<>(
                new ApiResponse(true, "Cart cleared successfully"),
                HttpStatus.OK
        );
    }
}
