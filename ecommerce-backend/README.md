# E-Commerce Backend Platform

A production-ready backend system for an e-commerce platform built with Spring Boot 3, featuring JWT authentication, comprehensive product management, shopping cart functionality, order processing, and Stripe payment integration.

## 🚀 Features

### User Authentication & Authorization
- User registration with email validation
- JWT-based login/authentication
- Role-based access control (USER, ADMIN)
- Secure password hashing with BCrypt
- Token expiration management

### Product Management
- Create, Read, Update, Delete (CRUD) operations
- Product inventory management
- Category-based filtering
- Full-text search across products
- Product availability status tracking
- SKU management

### Shopping Cart
- Add/remove products from cart
- Update product quantities
- Real-time cart totals calculation
- User-specific cart isolation
- Stock validation before adding items

### Order Management
- Create orders from cart items
- Order history per user
- Order status tracking (PENDING, CONFIRMED, PROCESSING, SHIPPED, DELIVERED, CANCELLED)
- Shipping details management
- Order item details preservation

### Payment Processing
- Stripe payment gateway integration
- Payment status tracking
- Secure payment processing
- Transaction ID management
- Payment failure handling

### Error Handling
- Global exception handling
- Meaningful error messages
- Proper HTTP status codes (200, 201, 400, 401, 404, 500)
- Validation error feedback

## 📋 Tech Stack

- **Framework**: Spring Boot 3.2.0
- **Language**: Java 17
- **Database**: H2 (Development), MySQL (Production)
- **Authentication**: Spring Security + JWT (JJWT)
- **ORM**: Spring Data JPA & Hibernate
- **Payment**: Stripe Java SDK
- **Build Tool**: Maven
- **Testing**: JUnit 5, Mockito

## 🛠️ Prerequisites

- Java 17 or higher
- Maven 3.8.0 or higher
- Git

## 📦 Installation

1. **Clone the repository** (if applicable):
```bash
git clone <repository-url>
cd ecommerce-backend
```

2. **Build the project**:
```bash
mvn clean install
```

3. **Run the application**:
```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

## ⚙️ Configuration

### Environment Variables
Create an `application.properties` file in `src/main/resources/`:

```properties
# JWT Configuration
app.jwtSecret=your-very-long-and-complex-secret-key
app.jwtExpirationMillis=86400000

# Stripe Configuration
stripe.api.key=sk_test_your_stripe_key_here

# Database Configuration (for MySQL)
spring.datasource.url=jdbc:mysql://localhost:3306/ecommerce
spring.datasource.username=root
spring.datasource.password=password
spring.jpa.hibernate.ddl-auto=update
```

## 📚 API Documentation

### Base URL
```
http://localhost:8080/api
```

### Authentication Endpoints

#### Register User
```http
POST /auth/register
Content-Type: application/json

{
  "username": "john_doe",
  "email": "john@example.com",
  "password": "securePassword123",
  "firstName": "John",
  "lastName": "Doe"
}
```

**Response (201 Created)**:
```json
{
  "success": true,
  "message": "Registration successful",
  "data": {
    "token": "eyJhbGciOiJIUzUxMiJ9...",
    "id": 1,
    "username": "john_doe",
    "email": "john@example.com"
  }
}
```

#### Login
```http
POST /auth/login
Content-Type: application/json

{
  "username": "john_doe",
  "password": "securePassword123"
}
```

**Response (200 OK)**:
```json
{
  "success": true,
  "message": "Login successful",
  "data": {
    "token": "eyJhbGciOiJIUzUxMiJ9...",
    "id": 1,
    "username": "john_doe",
    "email": "john@example.com"
  }
}
```

### Product Endpoints

#### Get All Products
```http
GET /products
Authorization: Bearer <token>
```

#### Get Available Products
```http
GET /products/available
Authorization: Bearer <token>
```

#### Get Product by ID
```http
GET /products/{id}
Authorization: Bearer <token>
```

#### Search Products
```http
GET /products/search?q=laptop
Authorization: Bearer <token>
```

#### Get Products by Category
```http
GET /products/category/{category}
Authorization: Bearer <token>
```

#### Create Product (Admin Only)
```http
POST /products
Authorization: Bearer <admin_token>
Content-Type: application/json

{
  "name": "Laptop",
  "description": "High-performance laptop",
  "price": 999.99,
  "stockQuantity": 50,
  "category": "Electronics",
  "imageUrl": "https://example.com/laptop.jpg",
  "sku": "LAPTOP-001"
}
```

#### Update Product (Admin Only)
```http
PUT /products/{id}
Authorization: Bearer <admin_token>
Content-Type: application/json

{
  "price": 1099.99,
  "stockQuantity": 45
}
```

#### Delete Product (Admin Only)
```http
DELETE /products/{id}
Authorization: Bearer <admin_token>
```

### Cart Endpoints

#### Get Cart
```http
GET /cart
Authorization: Bearer <token>
```

**Response**:
```json
{
  "success": true,
  "message": "Cart retrieved successfully",
  "data": {
    "id": 1,
    "items": [
      {
        "id": 1,
        "productId": 1,
        "productName": "Laptop",
        "quantity": 1,
        "unitPrice": 999.99,
        "totalPrice": 999.99
      }
    ],
    "totalPrice": 999.99,
    "totalItems": 1
  }
}
```

#### Add to Cart
```http
POST /cart/add
Authorization: Bearer <token>
Content-Type: application/json

{
  "productId": 1,
  "quantity": 2
}
```

#### Update Cart Item
```http
PUT /cart/items/{cartItemId}?quantity=3
Authorization: Bearer <token>
```

#### Remove from Cart
```http
DELETE /cart/items/{cartItemId}
Authorization: Bearer <token>
```

#### Clear Cart
```http
DELETE /cart/clear
Authorization: Bearer <token>
```

### Order Endpoints

#### Create Order
```http
POST /orders
Authorization: Bearer <token>
Content-Type: application/json

{
  "shippingAddress": "123 Main Street",
  "shippingCity": "New York",
  "shippingState": "NY",
  "shippingZip": "10001",
  "shippingCountry": "USA",
  "phoneNumber": "555-1234567"
}
```

**Response (201 Created)**:
```json
{
  "success": true,
  "message": "Order created successfully",
  "data": {
    "id": 1,
    "userId": 1,
    "totalPrice": 999.99,
    "status": "PENDING",
    "paymentStatus": "PENDING",
    "items": [...],
    "shippingAddress": "123 Main Street",
    "shippingCity": "New York",
    "shippingState": "NY",
    "shippingZip": "10001",
    "shippingCountry": "USA",
    "createdAt": 1699564800000
  }
}
```

#### Get User Orders
```http
GET /orders
Authorization: Bearer <token>
```

#### Get Order by ID
```http
GET /orders/{orderId}
Authorization: Bearer <token>
```

#### Update Order Status (Admin Only)
```http
PUT /orders/{orderId}/status?status=SHIPPED
Authorization: Bearer <admin_token>
```

### Payment Endpoints

#### Process Payment
```http
POST /payments/process
Authorization: Bearer <token>
Content-Type: application/json

{
  "orderId": 1,
  "paymentMethod": "STRIPE",
  "stripeToken": "tok_visa"
}
```

**Response**:
```json
{
  "success": true,
  "message": "Payment processed successfully",
  "data": {
    "id": 1,
    "orderId": 1,
    "amount": 999.99,
    "status": "COMPLETED",
    "paymentMethod": "STRIPE",
    "transactionId": "ch_123456789",
    "currency": "USD"
  }
}
```

#### Get Payment by Order
```http
GET /payments/order/{orderId}
Authorization: Bearer <token>
```

## 🧪 Testing

### Run All Tests
```bash
mvn test
```

### Run Specific Test Class
```bash
mvn test -Dtest=AuthenticationServiceTest
```

### Test Coverage
```bash
mvn clean test jacoco:report
```

Test files include:
- `AuthenticationServiceTest`: User registration and login
- `CartServiceTest`: Cart operations and validations
- `ProductServiceTest`: Product CRUD operations
- `OrderServiceTest`: Order creation and management

## 🔒 Security Features

1. **JWT Token-Based Authentication**
   - Tokens expire after 24 hours
   - Secret key stored securely
   - Token validation on every request

2. **Password Security**
   - BCrypt hashing with salt
   - Minimum 6 characters requirement
   - No plaintext storage

3. **Role-Based Access Control**
   - USER role for regular users
   - ADMIN role for administrative operations
   - Endpoint-level authorization

4. **Data Validation**
   - Input validation on all DTOs
   - Business logic validation in services
   - Meaningful error messages

5. **CORS Configuration**
   - Allowed specific origins
   - Credential-based requests support

## 📊 Database Schema

### Users Table
- id (PK)
- username (UNIQUE)
- email (UNIQUE)
- password (hashed)
- firstName, lastName
- phoneNumber, address, city, state, zipCode, country
- roles (ElementCollection)
- isActive
- createdAt, updatedAt

### Products Table
- id (PK)
- name, description
- price (BigDecimal)
- stockQuantity
- imageUrl, category, sku
- isAvailable
- createdAt, updatedAt

### Carts Table
- id (PK)
- userId (FK to Users, UNIQUE)
- createdAt, updatedAt

### CartItems Table
- id (PK)
- cartId (FK to Carts)
- productId (FK to Products)
- quantity
- unitPrice
- createdAt, updatedAt

### Orders Table
- id (PK)
- userId (FK to Users)
- totalPrice
- status (OrderStatus enum)
- paymentStatus (PaymentStatus enum)
- shippingAddress, shippingCity, shippingState, shippingZip, shippingCountry
- phoneNumber
- createdAt, updatedAt

### OrderItems Table
- id (PK)
- orderId (FK to Orders)
- productId (FK to Products)
- quantity
- unitPrice
- createdAt

### Payments Table
- id (PK)
- orderId (FK to Orders, UNIQUE)
- amount
- status (PaymentStatus enum)
- paymentMethod
- transactionId (UNIQUE)
- stripePaymentIntentId
- currency
- createdAt, updatedAt

## 🚀 Deployment

### Production Checklist
1. Change JWT secret to a strong, random key
2. Configure MySQL database
3. Set Stripe API key from environment variables
4. Enable HTTPS
5. Set appropriate CORS origins
6. Enable security headers
7. Configure logging
8. Set up monitoring and alerts

### Docker Deployment
```dockerfile
FROM openjdk:17-jdk-slim
COPY target/ecommerce-backend-1.0.0.jar app.jar
ENTRYPOINT ["java", "-jar", "app.jar"]
```

## 📝 Example Usage Workflow

1. **Register a new user**
   ```bash
   curl -X POST http://localhost:8080/api/auth/register \
     -H "Content-Type: application/json" \
     -d '{
       "username": "john",
       "email": "john@example.com",
       "password": "pass123",
       "firstName": "John",
       "lastName": "Doe"
     }'
   ```

2. **Browse products**
   ```bash
   curl -X GET http://localhost:8080/api/products/available \
     -H "Authorization: Bearer <token>"
   ```

3. **Add to cart**
   ```bash
   curl -X POST http://localhost:8080/api/cart/add \
     -H "Authorization: Bearer <token>" \
     -H "Content-Type: application/json" \
     -d '{
       "productId": 1,
       "quantity": 2
     }'
   ```

4. **Create order**
   ```bash
   curl -X POST http://localhost:8080/api/orders \
     -H "Authorization: Bearer <token>" \
     -H "Content-Type: application/json" \
     -d '{
       "shippingAddress": "123 Main St",
       "shippingCity": "City",
       "shippingState": "ST",
       "shippingZip": "12345",
       "shippingCountry": "Country",
       "phoneNumber": "5551234567"
     }'
   ```

5. **Process payment**
   ```bash
   curl -X POST http://localhost:8080/api/payments/process \
     -H "Authorization: Bearer <token>" \
     -H "Content-Type: application/json" \
     -d '{
       "orderId": 1,
       "paymentMethod": "STRIPE",
       "stripeToken": "tok_visa"
     }'
   ```

## 🤝 Contributing

Contributions are welcome! Please:
1. Fork the repository
2. Create a feature branch
3. Commit your changes
4. Push to the branch
5. Create a Pull Request

## 📄 License

This project is licensed under the MIT License - see the LICENSE file for details.

## 📞 Support

For issues and questions, please create an issue in the repository or contact the development team.

## 🙏 Acknowledgments

Built with Spring Boot, Spring Security, and best practices for RESTful API design and microservices architecture.
