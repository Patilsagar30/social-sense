# E-Commerce Backend - Project Structure Documentation

## Directory Structure

```
ecommerce-backend/
├── src/
│   ├── main/
│   │   ├── java/com/ecommerce/
│   │   │   ├── EcommerceApplication.java          # Spring Boot entry point
│   │   │   ├── config/
│   │   │   │   ├── SecurityConfig.java            # Spring Security configuration
│   │   │   │   └── WebConfig.java                 # CORS and web configuration
│   │   │   ├── controller/
│   │   │   │   ├── AuthenticationController.java  # Auth endpoints
│   │   │   │   ├── ProductController.java         # Product CRUD endpoints
│   │   │   │   ├── CartController.java            # Cart management endpoints
│   │   │   │   ├── OrderController.java           # Order endpoints
│   │   │   │   └── PaymentController.java         # Payment processing endpoints
│   │   │   ├── service/
│   │   │   │   ├── AuthenticationService.java     # User registration & login
│   │   │   │   ├── ProductService.java            # Product business logic
│   │   │   │   ├── CartService.java               # Cart management logic
│   │   │   │   └── OrderService.java              # Order processing logic
│   │   │   ├── payment/
│   │   │   │   └── PaymentService.java            # Stripe payment integration
│   │   │   ├── model/
│   │   │   │   ├── User.java                      # User entity
│   │   │   │   ├── Product.java                   # Product entity
│   │   │   │   ├── Cart.java                      # Cart entity
│   │   │   │   ├── CartItem.java                  # Cart item entity
│   │   │   │   ├── Order.java                     # Order entity
│   │   │   │   ├── OrderItem.java                 # Order item entity
│   │   │   │   ├── Payment.java                   # Payment entity
│   │   │   │   ├── Role.java                      # Role enum
│   │   │   │   ├── OrderStatus.java               # Order status enum
│   │   │   │   └── PaymentStatus.java             # Payment status enum
│   │   │   ├── repository/
│   │   │   │   ├── UserRepository.java            # User data access
│   │   │   │   ├── ProductRepository.java         # Product data access
│   │   │   │   ├── CartRepository.java            # Cart data access
│   │   │   │   ├── CartItemRepository.java        # Cart item data access
│   │   │   │   ├── OrderRepository.java           # Order data access
│   │   │   │   ├── OrderItemRepository.java       # Order item data access
│   │   │   │   └── PaymentRepository.java         # Payment data access
│   │   │   ├── dto/
│   │   │   │   ├── RegisterRequest.java           # User registration DTO
│   │   │   │   ├── LoginRequest.java              # User login DTO
│   │   │   │   ├── AuthResponse.java              # Auth response DTO
│   │   │   │   ├── ProductDTO.java                # Product DTO
│   │   │   │   ├── CartDTO.java                   # Cart DTO
│   │   │   │   ├── CartItemDTO.java               # Cart item DTO
│   │   │   │   ├── AddToCartRequest.java          # Add to cart request DTO
│   │   │   │   ├── OrderDTO.java                  # Order DTO
│   │   │   │   ├── OrderItemDTO.java              # Order item DTO
│   │   │   │   ├── CreateOrderRequest.java        # Create order request DTO
│   │   │   │   ├── PaymentDTO.java                # Payment DTO
│   │   │   │   ├── ProcessPaymentRequest.java     # Process payment request DTO
│   │   │   │   └── ApiResponse.java               # Generic API response wrapper
│   │   │   ├── security/
│   │   │   │   ├── JwtTokenProvider.java          # JWT token generation & validation
│   │   │   │   ├── JwtAuthenticationFilter.java   # JWT filter for requests
│   │   │   │   ├── JwtAuthenticationEntryPoint.java # JWT error handling
│   │   │   │   └── CustomUserDetailsService.java  # Custom user details loader
│   │   │   └── exception/
│   │   │       ├── ResourceNotFoundException.java # 404 exception
│   │   │       ├── BadRequestException.java       # 400 exception
│   │   │       ├── UnauthorizedException.java     # 401 exception
│   │   │       └── GlobalExceptionHandler.java    # Global exception handler
│   │   └── resources/
│   │       ├── application.properties             # Development config
│   │       ├── application-prod.properties        # Production config
│   │       └── data.sql                           # Sample data script
│   └── test/
│       └── java/com/ecommerce/
│           ├── AuthenticationServiceTest.java     # Auth service tests
│           ├── ProductServiceTest.java            # Product service tests
│           ├── CartServiceTest.java               # Cart service tests
│           └── OrderServiceTest.java              # Order service tests
├── pom.xml                                        # Maven configuration
└── README.md                                      # Project documentation
```

## Key Design Patterns Used

### 1. Layered Architecture
- **Controller Layer**: Handles HTTP requests/responses
- **Service Layer**: Contains business logic and validations
- **Repository Layer**: Manages data persistence
- **Model/Entity Layer**: Domain objects

### 2. DTO Pattern
- Separates API contracts from internal models
- Enables version-independent APIs
- Simplifies data transformation

### 3. Exception Handling
- Global exception handler for consistent error responses
- Custom exceptions for different error scenarios
- Meaningful error messages for clients

### 4. Security Pattern
- JWT-based stateless authentication
- Role-based authorization with Spring Security
- Password encryption with BCrypt
- CORS configuration for frontend integration

### 5. Repository Pattern
- Spring Data JPA repositories for CRUD operations
- Custom query methods for complex searches
- Transaction management

## Core Workflows

### User Registration & Authentication Flow
1. User submits registration request
2. Validate input and check for duplicates
3. Hash password with BCrypt
4. Create user with default ROLE_USER
5. Create empty cart for user
6. Generate JWT token
7. Return token and user info to client

### Product Search & Browse Flow
1. Client requests available products
2. Service queries database
3. Returns product list with pagination support
4. Client can filter by category or search term

### Shopping Cart Flow
1. Client adds product to cart
2. System validates product availability and stock
3. Check if item already in cart (update vs. add)
4. Update cart and return updated cart details
5. Client can modify quantities or remove items

### Order Creation Flow
1. Client creates order from cart
2. Validate cart is not empty
3. Create order with items from cart
4. Preserve product prices at order time
5. Clear cart after order creation
6. Return order details

### Payment Processing Flow
1. Client initiates payment with Stripe token
2. Create payment record in database
3. Call Stripe API to process charge
4. Update payment status based on response
5. Update order payment status
6. Return payment confirmation

## Data Relationships

```
User (1) ---has--- (1) Cart
User (1) ---has many--- (N) Orders
Order (1) ---has many--- (N) OrderItems
OrderItem (N) ---refers to--- (1) Product
CartItem (N) ---has--- (1) Cart
CartItem (N) ---refers to--- (1) Product
Order (1) ---has one--- (1) Payment
```

## Security Considerations

1. **Authentication**: JWT tokens with 24-hour expiration
2. **Authorization**: Role-based access control (RBAC)
3. **Password Security**: BCrypt hashing with salt
4. **HTTPS**: Recommended for production
5. **CORS**: Configured for frontend origins
6. **Input Validation**: All endpoints validate input
7. **SQL Injection Prevention**: Spring Data JPA parameterized queries
8. **CSRF Protection**: Disabled for REST API (STATELESS)

## Performance Considerations

1. **Lazy Loading**: Collections use lazy loading to avoid N+1 queries
2. **Database Indexing**: Primary keys and foreign keys indexed
3. **Connection Pooling**: HikariCP for connection management
4. **Caching**: Spring Cache support can be added
5. **Pagination**: API supports pagination for large datasets

## Error Handling Strategy

All API responses follow a consistent format:
```json
{
  "success": boolean,
  "message": string,
  "data": object,
  "timestamp": datetime
}
```

HTTP Status Codes:
- 200 OK: Successful request
- 201 Created: Resource successfully created
- 400 Bad Request: Invalid input or business logic error
- 401 Unauthorized: Missing or invalid authentication
- 404 Not Found: Resource not found
- 500 Internal Server Error: Server error

## Testing Strategy

- **Unit Tests**: Service layer tests with Mockito
- **Mock Objects**: Repository and dependency mocking
- **Test Coverage**: Core services and business logic
- **Integration Tests**: Can be added for end-to-end flows

## Deployment Checklist

- [ ] Change JWT secret to secure random value
- [ ] Set Stripe API key from environment
- [ ] Configure production database
- [ ] Enable HTTPS
- [ ] Set appropriate CORS origins
- [ ] Enable security headers (HSTS, CSP, etc.)
- [ ] Configure logging and monitoring
- [ ] Set up API rate limiting
- [ ] Enable database backups
- [ ] Configure CI/CD pipeline

## Future Enhancement Opportunities

1. Add pagination to product and order listings
2. Implement product reviews and ratings
3. Add wishlist functionality
4. Implement coupon and discount codes
5. Add order tracking updates
6. Send email notifications for orders
7. Implement admin dashboard
8. Add advanced search filters
9. Implement inventory alerts
10. Add analytics and reporting
