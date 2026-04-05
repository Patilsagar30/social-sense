# Quick Reference Guide - E-Commerce Backend

## 🚀 Quick Start (3 Steps)

### 1. Build
```bash
mvn clean install
```

### 2. Run
```bash
mvn spring-boot:run
```

### 3. Test
```bash
curl http://localhost:8080/api/products
```

## 📋 API Quick Reference

### Authentication
```
POST /auth/register        → Register new user
POST /auth/login          → Login and get JWT token
```

### Products
```
GET  /products            → List all products
GET  /products/available  → List available products
GET  /products/{id}       → Get product by ID
GET  /products/category/{cat} → Get by category
GET  /products/search?q=term → Search products
POST /products            → Create product (ADMIN)
PUT  /products/{id}       → Update product (ADMIN)
DELETE /products/{id}     → Delete product (ADMIN)
```

### Cart
```
GET    /cart              → View cart
POST   /cart/add          → Add to cart
PUT    /cart/items/{id}   → Update quantity
DELETE /cart/items/{id}   → Remove item
DELETE /cart/clear        → Clear cart
```

### Orders
```
POST /orders              → Create order
GET  /orders              → User's orders
GET  /orders/{id}         → Get order by ID
PUT  /orders/{id}/status  → Update status (ADMIN)
```

### Payments
```
POST /payments/process       → Process payment
GET  /payments/order/{id}    → Get payment by order
```

## 🔑 Authentication

### Get Token
```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username":"user","password":"pass"}'
```

### Use Token
```bash
curl -H "Authorization: Bearer <token>" \
  http://localhost:8080/api/cart
```

## 💾 Database

### Development (H2)
- Auto-created
- Access: `http://localhost:8080/h2-console`
- URL: `jdbc:h2:mem:testdb`

### Production (MySQL)
```sql
CREATE DATABASE ecommerce_prod;
CREATE USER 'ecommerce'@'localhost' IDENTIFIED BY 'password';
GRANT ALL ON ecommerce_prod.* TO 'ecommerce'@'localhost';
```

## 🔐 Key Credentials

### Default Admin (from data.sql)
- Username: `admin`
- Password: `password` (hashed in DB)
- Note: Manually add ROLE_ADMIN after registration

### Test User (from data.sql)
- Username: `john`
- Email: `john@example.com`

## 📊 Key Entities

```
User (1) ←→ (1) Cart
User (1) ←→ (N) Orders
Order (1) ←→ (N) OrderItems
Product ← (N) OrderItems
Cart ←→ (N) CartItems
Product ← (N) CartItems
Order (1) ←→ (1) Payment
```

## 🧪 Test Stripe Cards

| Status | Card | Exp | CVC |
|--------|------|-----|-----|
| Success | 4242 4242 4242 4242 | 12/25 | 123 |
| Decline | 4000 0000 0000 0002 | 12/25 | 123 |

## 📁 Project Structure

```
src/main/java/com/ecommerce/
├── config/       → Spring Security, CORS
├── controller/   → REST endpoints
├── service/      → Business logic
├── repository/   → Database access
├── model/        → JPA entities
├── dto/          → Data transfer objects
├── security/     → JWT, authentication
├── exception/    → Error handling
└── payment/      → Stripe integration
```

## 🛠️ Common Commands

```bash
# Build project
mvn clean install

# Run application
mvn spring-boot:run

# Run tests
mvn test

# Run specific test
mvn test -Dtest=ProductServiceTest

# Build without tests
mvn clean install -DskipTests

# View test reports
mvn site
open target/site/index.html

# Generate project info
mvn clean package site

# Docker build
mvn clean package
docker build -t ecommerce .
docker run -p 8080:8080 ecommerce
```

## 🔍 Debugging

### Enable Debug Logging
```properties
logging.level.com.ecommerce=DEBUG
logging.level.org.springframework.security=DEBUG
```

### Check Application Status
```bash
# Test API health
curl http://localhost:8080/api/products

# Check database (H2)
open http://localhost:8080/h2-console
```

### View Logs
```bash
# Maven
mvn spring-boot:run | grep "ERROR\|WARN"

# JAR
java -jar target/*.jar 2>&1 | head -n 100
```

## 📝 Example Workflow

```bash
# 1. Register user
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "username":"john",
    "email":"john@test.com",
    "password":"pass123",
    "firstName":"John",
    "lastName":"Doe"
  }'
# Save token from response

# 2. Get products
curl -X GET http://localhost:8080/api/products \
  -H "Authorization: Bearer <token>"

# 3. Add to cart
curl -X POST http://localhost:8080/api/cart/add \
  -H "Authorization: Bearer <token>" \
  -H "Content-Type: application/json" \
  -d '{"productId":1,"quantity":2}'

# 4. Create order
curl -X POST http://localhost:8080/api/orders \
  -H "Authorization: Bearer <token>" \
  -H "Content-Type: application/json" \
  -d '{
    "shippingAddress":"123 Main St",
    "shippingCity":"NYC",
    "shippingState":"NY",
    "shippingZip":"10001",
    "shippingCountry":"USA",
    "phoneNumber":"5551234567"
  }'
# Save order ID

# 5. Process payment
curl -X POST http://localhost:8080/api/payments/process \
  -H "Authorization: Bearer <token>" \
  -H "Content-Type: application/json" \
  -d '{
    "orderId":1,
    "paymentMethod":"STRIPE",
    "stripeToken":"tok_visa"
  }'
```

## ✅ Verification Checklist

- [ ] Java 17 installed: `java -version`
- [ ] Maven installed: `mvn -version`
- [ ] Project builds: `mvn clean install`
- [ ] Application starts: `mvn spring-boot:run`
- [ ] API accessible: `curl http://localhost:8080/api/products`
- [ ] Registration works: Create test user
- [ ] Login works: Get JWT token
- [ ] Cart works: Add products
- [ ] Orders work: Create order
- [ ] Payments work: Process with test card

## 📞 Common Issues & Fixes

| Issue | Fix |
|-------|-----|
| Port 8080 in use | Change: `server.port=8081` |
| Maven not found | Add to PATH or use full path |
| Java wrong version | Set JAVA_HOME or install Java 17 |
| H2 console not working | Check h2.console.enabled=true |
| Database error | Verify MySQL running and credentials |
| JWT expired | Login again to get new token |
| Payment failed | Use test card 4242 4242 4242 4242 |

## 📚 Documentation Files

- **README.md** - Full project documentation
- **ARCHITECTURE.md** - System design and patterns
- **API_TESTING_GUIDE.md** - Complete API examples
- **SETUP_GUIDE.md** - Environment setup
- **IMPLEMENTATION_SUMMARY.md** - Features summary
- **FILE_MANIFEST.md** - File listing

## 🌐 URLs

| Purpose | URL |
|---------|-----|
| API Base | http://localhost:8080/api |
| H2 Console | http://localhost:8080/h2-console |
| Products | http://localhost:8080/api/products |
| Cart | http://localhost:8080/api/cart |
| Orders | http://localhost:8080/api/orders |

## 🔄 Response Format

```json
{
  "success": true,
  "message": "Operation successful",
  "data": { /* actual data */ },
  "timestamp": "2024-01-15T10:30:45.123456"
}
```

## 📊 Status Codes

| Code | Meaning |
|------|---------|
| 200 | Success |
| 201 | Created |
| 400 | Bad Request (Validation) |
| 401 | Unauthorized (No/Invalid token) |
| 404 | Not Found |
| 500 | Server Error |

## 🎯 Next Steps

1. ✅ Build the project
2. ✅ Run the application
3. ✅ Test endpoints with cURL or Postman
4. ✅ Read full documentation
5. ✅ Integrate with frontend
6. ✅ Deploy to production

## 💡 Pro Tips

- Always include `Content-Type: application/json` header
- Always include `Authorization: Bearer <token>` header for protected endpoints
- Use test cards for payment testing
- Check logs for detailed error messages
- Save tokens in environment variables for testing
- Use Postman collections for easier API testing

---

**Start Here**: `mvn spring-boot:run`  
**API Docs**: See README.md or API_TESTING_GUIDE.md  
**Questions**: Check TROUBLESHOOTING in SETUP_GUIDE.md
