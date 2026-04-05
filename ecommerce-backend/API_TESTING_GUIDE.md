# API Testing & Integration Guide

This guide provides complete examples for testing and integrating with the E-Commerce Backend API.

## Quick Start Setup

### 1. Start the Application
```bash
cd ecommerce-backend
mvn clean install
mvn spring-boot:run
```

The API will be available at `http://localhost:8080/api`

### 2. Test with cURL or Postman

## Complete Workflow Examples

### Scenario 1: Customer Journey (Register → Browse → Cart → Order → Payment)

#### Step 1: Register New User
```bash
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "username": "customer1",
    "email": "customer1@example.com",
    "password": "SecurePass123",
    "firstName": "John",
    "lastName": "Customer"
  }'
```

Response:
```json
{
  "success": true,
  "message": "Registration successful",
  "data": {
    "token": "eyJhbGciOiJIUzUxMiJ9.eyJzdWIiOiJjdXN0b21lcjEiLCJpYXQiOjE2OTk1NjQ4NzksImV4cCI6MTY5OTY1MTI3OX0.abc...",
    "type": "Bearer",
    "id": 4,
    "username": "customer1",
    "email": "customer1@example.com"
  },
  "timestamp": "2024-01-15T10:30:45.123456"
}
```

Save the token for subsequent requests.

#### Step 2: View Available Products
```bash
curl -X GET http://localhost:8080/api/products/available \
  -H "Authorization: Bearer eyJhbGciOiJIUzUxMiJ9..."
```

Response:
```json
{
  "success": true,
  "message": "Available products retrieved successfully",
  "data": [
    {
      "id": 1,
      "name": "Laptop Pro",
      "description": "High-performance laptop with 16GB RAM and 512GB SSD",
      "price": 999.99,
      "stockQuantity": 50,
      "imageUrl": null,
      "category": "Electronics",
      "sku": "LAPTOP-001",
      "isAvailable": true
    },
    {
      "id": 2,
      "name": "Wireless Mouse",
      "description": "Ergonomic wireless mouse with 3-year battery life",
      "price": 29.99,
      "stockQuantity": 200,
      "imageUrl": null,
      "category": "Electronics",
      "sku": "MOUSE-001",
      "isAvailable": true
    }
  ]
}
```

#### Step 3: Add Products to Cart
```bash
curl -X POST http://localhost:8080/api/cart/add \
  -H "Authorization: Bearer eyJhbGciOiJIUzUxMiJ9..." \
  -H "Content-Type: application/json" \
  -d '{
    "productId": 1,
    "quantity": 1
  }'
```

Response:
```json
{
  "success": true,
  "message": "Product added to cart successfully",
  "data": {
    "id": 4,
    "items": [
      {
        "id": 1,
        "productId": 1,
        "productName": "Laptop Pro",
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

#### Step 4: View Cart
```bash
curl -X GET http://localhost:8080/api/cart \
  -H "Authorization: Bearer eyJhbGciOiJIUzUxMiJ9..."
```

#### Step 5: Add Another Product
```bash
curl -X POST http://localhost:8080/api/cart/add \
  -H "Authorization: Bearer eyJhbGciOiJIUzUxMiJ9..." \
  -H "Content-Type: application/json" \
  -d '{
    "productId": 2,
    "quantity": 2
  }'
```

#### Step 6: Create Order
```bash
curl -X POST http://localhost:8080/api/orders \
  -H "Authorization: Bearer eyJhbGciOiJIUzUxMiJ9..." \
  -H "Content-Type: application/json" \
  -d '{
    "shippingAddress": "123 Main Street, Apt 4B",
    "shippingCity": "New York",
    "shippingState": "NY",
    "shippingZip": "10001",
    "shippingCountry": "USA",
    "phoneNumber": "555-123-4567"
  }'
```

Response:
```json
{
  "success": true,
  "message": "Order created successfully",
  "data": {
    "id": 1,
    "userId": 4,
    "items": [
      {
        "id": 1,
        "productId": 1,
        "productName": "Laptop Pro",
        "quantity": 1,
        "unitPrice": 999.99,
        "totalPrice": 999.99
      },
      {
        "id": 2,
        "productId": 2,
        "productName": "Wireless Mouse",
        "quantity": 2,
        "unitPrice": 29.99,
        "totalPrice": 59.98
      }
    ],
    "totalPrice": 1059.97,
    "status": "PENDING",
    "paymentStatus": "PENDING",
    "shippingAddress": "123 Main Street, Apt 4B",
    "shippingCity": "New York",
    "shippingState": "NY",
    "shippingZip": "10001",
    "shippingCountry": "USA",
    "phoneNumber": "555-123-4567",
    "createdAt": 1699564800000
  }
}
```

#### Step 7: Process Payment
```bash
curl -X POST http://localhost:8080/api/payments/process \
  -H "Authorization: Bearer eyJhbGciOiJIUzUxMiJ9..." \
  -H "Content-Type: application/json" \
  -d '{
    "orderId": 1,
    "paymentMethod": "STRIPE",
    "stripeToken": "tok_visa"
  }'
```

Response:
```json
{
  "success": true,
  "message": "Payment processed successfully",
  "data": {
    "id": 1,
    "orderId": 1,
    "amount": 1059.97,
    "status": "COMPLETED",
    "paymentMethod": "STRIPE",
    "transactionId": "ch_1234567890",
    "currency": "USD"
  }
}
```

### Scenario 2: Admin Operations

#### Register as Admin (first user created has ADMIN privileges granted separately)
```bash
# First, register
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "username": "admin",
    "email": "admin@example.com",
    "password": "AdminPass123",
    "firstName": "Admin",
    "lastName": "User"
  }'
```

Then manually update user roles in database or via admin panel to add `ROLE_ADMIN`.

#### Add New Product (Admin Only)
```bash
curl -X POST http://localhost:8080/api/products \
  -H "Authorization: Bearer <admin-token>" \
  -H "Content-Type: application/json" \
  -d '{
    "name": "USB-C Hub Pro",
    "description": "7-in-1 USB-C Hub with HDMI, USB 3.0, and SD Card Reader",
    "price": 79.99,
    "stockQuantity": 50,
    "category": "Accessories",
    "imageUrl": "https://example.com/usb-hub.jpg",
    "sku": "HUB-001"
  }'
```

#### Update Product (Admin Only)
```bash
curl -X PUT http://localhost:8080/api/products/6 \
  -H "Authorization: Bearer <admin-token>" \
  -H "Content-Type: application/json" \
  -d '{
    "price": 69.99,
    "stockQuantity": 45
  }'
```

#### Update Order Status (Admin Only)
```bash
curl -X PUT http://localhost:8080/api/orders/1/status?status=SHIPPED \
  -H "Authorization: Bearer <admin-token>"
```

#### Get Orders by Status (Admin Only)
```bash
curl -X GET http://localhost:8080/api/orders/status/PENDING \
  -H "Authorization: Bearer <admin-token>"
```

### Scenario 3: Error Handling Examples

#### Invalid Credentials
```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "username": "customer1",
    "password": "WrongPassword"
  }'
```

Response:
```json
{
  "success": false,
  "message": "Bad credentials",
  "timestamp": "2024-01-15T10:35:22.123456"
}
```

#### Insufficient Stock
```bash
curl -X POST http://localhost:8080/api/cart/add \
  -H "Authorization: Bearer <token>" \
  -H "Content-Type: application/json" \
  -d '{
    "productId": 1,
    "quantity": 1000
  }'
```

Response:
```json
{
  "success": false,
  "message": "Insufficient stock. Available: 50",
  "timestamp": "2024-01-15T10:36:45.123456"
}
```

#### Duplicate Email Registration
```bash
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "username": "newuser",
    "email": "customer1@example.com",
    "password": "Pass123",
    "firstName": "New",
    "lastName": "User"
  }'
```

Response:
```json
{
  "success": false,
  "message": "Email is already registered",
  "timestamp": "2024-01-15T10:37:12.123456"
}
```

#### Unauthorized Access
```bash
curl -X GET http://localhost:8080/api/orders/1
```

Response:
```json
{
  "success": false,
  "message": "Unauthorized"
}
```

#### Validation Error
```bash
curl -X POST http://localhost:8080/api/cart/add \
  -H "Authorization: Bearer <token>" \
  -H "Content-Type: application/json" \
  -d '{
    "productId": 1,
    "quantity": -5
  }'
```

Response:
```json
{
  "success": false,
  "message": "Validation failed: quantity: Quantity must be greater than 0",
  "timestamp": "2024-01-15T10:38:00.123456"
}
```

## Postman Collection Example

### Create a Postman Collection with the following requests:

1. **Register User** - POST
   - URL: `{{base_url}}/auth/register`
   - Body: Raw JSON with user details
   - Set variable: `token` = response.data.token

2. **Login** - POST
   - URL: `{{base_url}}/auth/login`
   - Body: Raw JSON with credentials
   - Set variable: `token` = response.data.token

3. **Get Available Products** - GET
   - URL: `{{base_url}}/products/available`
   - Header: Authorization: Bearer {{token}}

4. **Add to Cart** - POST
   - URL: `{{base_url}}/cart/add`
   - Header: Authorization: Bearer {{token}}
   - Body: Raw JSON with productId and quantity

5. **Get Cart** - GET
   - URL: `{{base_url}}/cart`
   - Header: Authorization: Bearer {{token}}

6. **Create Order** - POST
   - URL: `{{base_url}}/orders`
   - Header: Authorization: Bearer {{token}}
   - Body: Raw JSON with shipping details

7. **Process Payment** - POST
   - URL: `{{base_url}}/payments/process`
   - Header: Authorization: Bearer {{token}}
   - Body: Raw JSON with orderId and stripeToken

## Testing with Stripe Test Cards

For development testing, use these Stripe test card numbers:

- **Success**: `4242 4242 4242 4242`
- **Decline**: `4000 0000 0000 0002`
- **Declined with verification required**: `4000 0025 0000 3155`

Expiry date: Any future date (e.g., 12/25)
CVV: Any 3-4 digit number

## Integration Checklist

- [ ] API runs successfully on localhost:8080
- [ ] User registration creates new user
- [ ] Login returns valid JWT token
- [ ] Products can be retrieved
- [ ] Products can be added to cart
- [ ] Orders can be created
- [ ] Payment processing works with test Stripe card
- [ ] Admin can create/update products
- [ ] Authorization restricts admin endpoints
- [ ] Error handling returns proper status codes
- [ ] Validation prevents invalid data
- [ ] Cart is cleared after order creation

## Environment Variables for Production

```bash
export JWT_SECRET="your-very-long-secure-random-key-here"
export STRIPE_API_KEY="sk_live_your_real_stripe_key"
export DB_USERNAME="your_db_user"
export DB_PASSWORD="your_db_password"
export SPRING_PROFILES_ACTIVE="prod"
```

## Monitoring & Debugging

### Enable Debug Logging
Add to `application.properties`:
```properties
logging.level.com.ecommerce=DEBUG
logging.level.org.springframework.security=DEBUG
```

### H2 Console (Development)
Access at: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:testdb`
- Username: `sa`
- Password: (leave blank)

### Check Database Tables
```sql
SELECT * FROM users;
SELECT * FROM products;
SELECT * FROM orders;
SELECT * FROM payments;
```

## Performance Notes

- Maximum requests per day: Depends on hosting
- Average response time: 100-500ms
- Database connection pool: 5-10 connections
- JWT token size: ~500 bytes

## Troubleshooting

### Token Expired
Response: 401 Unauthorized
Solution: Request new token via login endpoint

### Product Not Found
Response: 404 Not Found
Solution: Verify product ID exists

### Cart Empty Error on Order Creation
Response: 400 Bad Request
Solution: Add items to cart before creating order

### Payment Failed
Response: 400 Bad Request
Solution: Check Stripe test card number and ensure API key is set

### No Bearer Token
Response: 401 Unauthorized
Solution: Include `Authorization: Bearer <token>` header

## Support & Documentation

- Full API documentation: See README.md
- Architecture details: See ARCHITECTURE.md
- Source code: Organized in src/main/java/com/ecommerce/
- Tests: src/test/java/com/ecommerce/
