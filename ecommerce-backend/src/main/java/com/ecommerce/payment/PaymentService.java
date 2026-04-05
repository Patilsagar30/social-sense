package com.ecommerce.payment;

import com.ecommerce.dto.PaymentDTO;
import com.ecommerce.exception.BadRequestException;
import com.ecommerce.exception.ResourceNotFoundException;
import com.ecommerce.model.Order;
import com.ecommerce.model.Payment;
import com.ecommerce.model.PaymentStatus;
import com.ecommerce.repository.OrderRepository;
import com.ecommerce.repository.PaymentRepository;
import com.stripe.Stripe;
import com.stripe.model.Charge;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

@Slf4j
@Service
public class PaymentService {

    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private OrderRepository orderRepository;

    @Value("${stripe.api.key}")
    private String stripeApiKey;

    @Transactional
    public PaymentDTO processPayment(Long orderId, String stripeToken) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found"));

        if (order.getPaymentStatus() != PaymentStatus.PENDING) {
            throw new BadRequestException("Order payment has already been processed");
        }

        // Create or get payment record
        Payment payment = paymentRepository.findByOrderId(orderId)
                .orElse(Payment.builder()
                        .order(order)
                        .amount(order.getTotalPrice())
                        .paymentMethod("STRIPE")
                        .currency("USD")
                        .build());

        payment.setStatus(PaymentStatus.PROCESSING);
        Payment savedPayment = paymentRepository.save(payment);

        try {
            // Set Stripe API key
            Stripe.apiKey = stripeApiKey;

            // Create charge
            Map<String, Object> chargeParams = new HashMap<>();
            chargeParams.put("amount", convertToCents(order.getTotalPrice()));
            chargeParams.put("currency", "usd");
            chargeParams.put("source", stripeToken);
            chargeParams.put("description", "Order ID: " + orderId);

            Charge charge = Charge.create(chargeParams);

            if (charge.getPaid()) {
                payment.setStatus(PaymentStatus.COMPLETED);
                payment.setTransactionId(charge.getId());
                payment.setStripePaymentIntentId(charge.getId());
                order.setPaymentStatus(PaymentStatus.COMPLETED);
            } else {
                payment.setStatus(PaymentStatus.FAILED);
                order.setPaymentStatus(PaymentStatus.FAILED);
            }

            paymentRepository.save(payment);
            orderRepository.save(order);

            return convertToDTO(payment);
        } catch (Exception e) {
            log.error("Payment processing failed: {}", e.getMessage());
            payment.setStatus(PaymentStatus.FAILED);
            order.setPaymentStatus(PaymentStatus.FAILED);
            paymentRepository.save(payment);
            orderRepository.save(order);
            throw new BadRequestException("Payment processing failed: " + e.getMessage());
        }
    }

    @Transactional(readOnly = true)
    public PaymentDTO getPaymentByOrder(Long orderId) {
        Payment payment = paymentRepository.findByOrderId(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Payment not found for order: " + orderId));
        return convertToDTO(payment);
    }

    private long convertToCents(BigDecimal amount) {
        return amount.multiply(new BigDecimal("100")).longValue();
    }

    private PaymentDTO convertToDTO(Payment payment) {
        return PaymentDTO.builder()
                .id(payment.getId())
                .orderId(payment.getOrder().getId())
                .amount(payment.getAmount())
                .status(payment.getStatus())
                .paymentMethod(payment.getPaymentMethod())
                .transactionId(payment.getTransactionId())
                .currency(payment.getCurrency())
                .build();
    }
}
