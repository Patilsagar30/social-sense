package com.ecommerce.controller;

import com.ecommerce.dto.ApiResponse;
import com.ecommerce.dto.PaymentDTO;
import com.ecommerce.dto.ProcessPaymentRequest;
import com.ecommerce.payment.PaymentService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    @PostMapping("/process")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<ApiResponse> processPayment(@Valid @RequestBody ProcessPaymentRequest request) {
        PaymentDTO payment = paymentService.processPayment(request.getOrderId(), request.getStripeToken());
        return new ResponseEntity<>(
                new ApiResponse(true, "Payment processed successfully", payment),
                HttpStatus.OK
        );
    }

    @GetMapping("/order/{orderId}")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<ApiResponse> getPaymentByOrder(@PathVariable Long orderId) {
        PaymentDTO payment = paymentService.getPaymentByOrder(orderId);
        return new ResponseEntity<>(
                new ApiResponse(true, "Payment retrieved successfully", payment),
                HttpStatus.OK
        );
    }
}
