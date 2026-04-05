package com.ecommerce.service;

import com.ecommerce.dto.CreateOrderRequest;
import com.ecommerce.exception.BadRequestException;
import com.ecommerce.exception.ResourceNotFoundException;
import com.ecommerce.model.*;
import com.ecommerce.repository.CartItemRepository;
import com.ecommerce.repository.OrderItemRepository;
import com.ecommerce.repository.OrderRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class OrderServiceTest {

    @Mock
    private OrderRepository orderRepository;

    @Mock
    private OrderItemRepository orderItemRepository;

    @Mock
    private CartService cartService;

    @Mock
    private CartItemRepository cartItemRepository;

    @InjectMocks
    private OrderService orderService;

    private User testUser;
    private Cart testCart;
    private Order testOrder;
    private CreateOrderRequest createOrderRequest;

    @BeforeEach
    void setUp() {
        testUser = User.builder()
                .id(1L)
                .username("testuser")
                .email("test@example.com")
                .build();

        testCart = Cart.builder()
                .id(1L)
                .user(testUser)
                .items(new ArrayList<>())
                .build();

        testUser.setCart(testCart);

        testOrder = Order.builder()
                .id(1L)
                .user(testUser)
                .status(OrderStatus.PENDING)
                .paymentStatus(PaymentStatus.PENDING)
                .totalPrice(new BigDecimal("99.99"))
                .build();

        createOrderRequest = CreateOrderRequest.builder()
                .shippingAddress("123 Main St")
                .shippingCity("City")
                .shippingState("State")
                .shippingZip("12345")
                .shippingCountry("Country")
                .phoneNumber("1234567890")
                .build();
    }

    @Test
    void testCreateOrderSuccess() {
        Product product = Product.builder()
                .id(1L)
                .name("Test Product")
                .price(new BigDecimal("99.99"))
                .stockQuantity(100L)
                .build();

        CartItem cartItem = CartItem.builder()
                .id(1L)
                .cart(testCart)
                .product(product)
                .quantity(1L)
                .unitPrice(new BigDecimal("99.99"))
                .build();

        testCart.getItems().add(cartItem);

        when(orderRepository.save(any(Order.class))).thenReturn(testOrder);
        when(orderItemRepository.save(any())).thenReturn(new OrderItem());
        doNothing().when(cartService).clearCart(testUser);

        var result = orderService.createOrder(testUser, createOrderRequest);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        verify(orderRepository, times(1)).save(any(Order.class));
    }

    @Test
    void testCreateOrderEmptyCart() {
        testUser.setCart(testCart);
        testCart.getItems().clear();

        assertThrows(BadRequestException.class, () -> orderService.createOrder(testUser, createOrderRequest));
    }

    @Test
    void testGetOrderByIdSuccess() {
        when(orderRepository.findById(1L)).thenReturn(Optional.of(testOrder));

        var result = orderService.getOrderById(1L, testUser);

        assertNotNull(result);
        assertEquals(1L, result.getId());
    }

    @Test
    void testGetOrderByIdUnauthorized() {
        User otherUser = User.builder()
                .id(2L)
                .username("otheruser")
                .build();

        when(orderRepository.findById(1L)).thenReturn(Optional.of(testOrder));

        assertThrows(BadRequestException.class, () -> orderService.getOrderById(1L, otherUser));
    }

    @Test
    void testUpdateOrderStatus() {
        when(orderRepository.findById(1L)).thenReturn(Optional.of(testOrder));
        when(orderRepository.save(any(Order.class))).thenReturn(testOrder);

        var result = orderService.updateOrderStatus(1L, OrderStatus.CONFIRMED);

        assertNotNull(result);
        verify(orderRepository, times(1)).save(any(Order.class));
    }
}
