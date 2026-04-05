# E-Commerce Backend - Setup & Build Instructions

## Prerequisites

### System Requirements
- **OS**: Windows, macOS, or Linux
- **Java**: JDK 17 or higher
- **Maven**: 3.8.0 or higher
- **MySQL**: 8.0+ (for production, optional for development)
- **Git**: Latest version

### Required Tools Installation

#### On Windows
```powershell
# Using Chocolatey (if installed)
choco install openjdk17
choco install maven
choco install git

# Or download manually:
# - JDK 17: https://www.oracle.com/java/technologies/javase/jdk17-archive-downloads.html
# - Maven: https://maven.apache.org/download.cgi
# - Git: https://git-scm.com/download/win
```

#### On macOS
```bash
# Using Homebrew
brew install openjdk@17
brew install maven
brew install git

# Set JAVA_HOME
export JAVA_HOME=$(/usr/libexec/java_home -v 17)
```

#### On Linux (Ubuntu/Debian)
```bash
sudo apt-get update
sudo apt-get install openjdk-17-jdk
sudo apt-get install maven
sudo apt-get install git
```

## Getting Started

### 1. Clone/Download Project
```bash
# If cloned
cd ecommerce-backend

# Or if you have the files, ensure you're in the project root
```

### 2. Verify Installation
```bash
# Check Java
java -version
# Should show: openjdk version "17.x.x"

# Check Maven
mvn -version
# Should show: Maven 3.8.x

# Check Git
git --version
# Should show: git version 2.x.x
```

### 3. Build Project
```bash
# Clean and build
mvn clean install

# This will:
# - Download all dependencies
# - Compile source code
# - Run unit tests
# - Package the application

# Build may take 2-5 minutes on first run
```

### 4. Run Application
```bash
# Using Maven
mvn spring-boot:run

# Or run the JAR directly
java -jar target/ecommerce-backend-1.0.0.jar
```

### 5. Verify Application Started
```
Look for message:
"Started EcommerceApplication in X.XXX seconds"
```

Open browser: `http://localhost:8080/h2-console`

## Development Setup

### IDE Setup

#### IntelliJ IDEA
1. File → Open → Select project root
2. Right-click pom.xml → Maven → Reimport
3. Run → Edit Configurations
4. Add new "Application" configuration
5. Main class: `com.ecommerce.EcommerceApplication`
6. Run/Debug

#### Visual Studio Code
```bash
# Install extensions
# - Extension Pack for Java
# - Spring Boot Extension Pack
# - Maven for Java

# Open project
code ecommerce-backend

# Run: Ctrl+Shift+D → Run Java Application
```

#### Eclipse
1. File → Import → Maven → Existing Maven Projects
2. Select project root
3. Finish
4. Right-click project → Run As → Spring Boot App

### Configure IDE Lombok Support

#### IntelliJ
1. File → Settings → Plugins
2. Search "Lombok"
3. Install and restart IDE

#### Eclipse
1. Download Lombok: https://projectlombok.org/download
2. Run: `java -jar lombok.jar`
3. Select Eclipse location
4. Restart Eclipse

#### VS Code
Automatic with Extension Pack for Java

## Configuration

### Development Configuration (Default)
File: `src/main/resources/application.properties`

```properties
# H2 Database (in-memory for testing)
spring.datasource.url=jdbc:h2:mem:testdb
spring.jpa.hibernate.ddl-auto=create-drop

# JWT (default development key)
app.jwtSecret=ecommercesecretkeythatshouldbeverylongandcomplexforproductionenvironmentnotthis123456789
app.jwtExpirationMillis=86400000

# Stripe (test key)
stripe.api.key=sk_test_your_stripe_key_here
```

### Production Configuration
File: `src/main/resources/application-prod.properties`

```properties
# MySQL Database
spring.datasource.url=jdbc:mysql://localhost:3306/ecommerce_prod
spring.datasource.username=${DB_USERNAME}
spring.datasource.password=${DB_PASSWORD}

# Secure JWT
app.jwtSecret=${JWT_SECRET}

# Stripe Live Key
stripe.api.key=${STRIPE_API_KEY}
```

### Environment Variables Setup

#### Windows (PowerShell)
```powershell
$env:JWT_SECRET="your-actual-secret-key-here"
$env:STRIPE_API_KEY="sk_live_your_key"
$env:DB_USERNAME="root"
$env:DB_PASSWORD="password"
$env:SPRING_PROFILES_ACTIVE="prod"

# Run with prod profile
mvn spring-boot:run -Dspring-boot.run.arguments="--spring.profiles.active=prod"
```

#### macOS/Linux (Bash)
```bash
export JWT_SECRET="your-actual-secret-key-here"
export STRIPE_API_KEY="sk_live_your_key"
export DB_USERNAME="root"
export DB_PASSWORD="password"
export SPRING_PROFILES_ACTIVE="prod"

# Run with prod profile
mvn spring-boot:run -Dspring-boot.run.arguments="--spring.profiles.active=prod"
```

## Database Setup

### Development (H2 - No Setup Required)
H2 in-memory database auto-initializes. Access console:
- URL: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:testdb`
- Username: `sa`
- Password: (empty)

### Production (MySQL)

#### Install MySQL
```bash
# Windows (using Chocolatey)
choco install mysql

# macOS (using Homebrew)
brew install mysql

# Linux (Ubuntu/Debian)
sudo apt-get install mysql-server
```

#### Create Database
```sql
CREATE DATABASE ecommerce_prod;
CREATE USER 'ecommerce'@'localhost' IDENTIFIED BY 'secure_password';
GRANT ALL PRIVILEGES ON ecommerce_prod.* TO 'ecommerce'@'localhost';
FLUSH PRIVILEGES;
```

#### Verify Connection
```bash
mysql -u ecommerce -p ecommerce_prod
```

## Stripe Setup

### Get Stripe API Key
1. Go to https://dashboard.stripe.com
2. Sign up for free account
3. Go to Developers → API Keys
4. Copy Secret Key (starts with `sk_test_` for testing)
5. Set in `stripe.api.key` in application.properties

### Test Cards
- Success: `4242 4242 4242 4242`
- Decline: `4000 0000 0000 0002`
- Any expiry date: 12/25
- Any CVC: 123

## Testing

### Run All Tests
```bash
mvn test
```

### Run Specific Test
```bash
mvn test -Dtest=AuthenticationServiceTest
```

### View Test Results
```
Tests run: X
Failures: 0
Errors: 0
Skipped: 0
```

## Troubleshooting

### Maven Issues

#### Maven not found
```bash
# Add to PATH or use full path
"C:\Program Files\Maven\bin\mvn" clean install
```

#### Dependency download fails
```bash
# Clear cache and retry
mvn clean
mvn -U install
```

#### OutOfMemory error
```bash
# Increase heap size
export MAVEN_OPTS="-Xmx1024m"
mvn clean install
```

### Java Issues

#### Java not found
```bash
# Set JAVA_HOME
export JAVA_HOME=/path/to/jdk17
export PATH=$JAVA_HOME/bin:$PATH
```

#### Wrong Java version
```bash
# Check current version
java -version

# Switch to Java 17 or update PATH
```

### Application Issues

#### Port 8080 already in use
```bash
# Windows: Find and kill process
netstat -ano | findstr :8080
taskkill /PID <PID> /F

# macOS/Linux
lsof -i :8080
kill -9 <PID>

# Or use different port
mvn spring-boot:run -Dspring-boot.run.arguments="--server.port=8081"
```

#### H2 console not accessible
```bash
# Ensure H2 dependency is in pom.xml
# Check application.properties for h2.console.enabled=true
# Restart application
```

#### Database connection error
```bash
# Verify MySQL is running:
# Windows: sc query mysql80
# macOS: brew services list
# Linux: sudo systemctl status mysql

# Check connection string:
# jdbc:mysql://localhost:3306/ecommerce_prod

# Verify credentials in application-prod.properties
```

## Build Artifacts

After `mvn clean install`:

```
target/
├── ecommerce-backend-1.0.0.jar          # Executable JAR
├── class-cache/                         # Compiled classes
├── generated-sources/                   # Generated code
└── surefire-reports/                    # Test reports
```

### Run JAR
```bash
java -jar target/ecommerce-backend-1.0.0.jar

# With properties
java -Dspring.profiles.active=prod \
     -Dapp.jwtSecret="your-key" \
     -jar target/ecommerce-backend-1.0.0.jar
```

## Docker Setup (Optional)

### Create Dockerfile
```dockerfile
FROM openjdk:17-jdk-slim
COPY target/ecommerce-backend-1.0.0.jar app.jar
ENV JAVA_OPTS="-Xmx512m -Xms256m"
ENTRYPOINT exec java $JAVA_OPTS -jar app.jar
```

### Build Docker Image
```bash
mvn clean package
docker build -t ecommerce-backend:1.0.0 .
```

### Run Docker Container
```bash
docker run -p 8080:8080 \
  -e SPRING_PROFILES_ACTIVE=prod \
  -e JWT_SECRET="your-key" \
  -e STRIPE_API_KEY="sk_..." \
  ecommerce-backend:1.0.0
```

## Development Workflow

### 1. Make Changes
```bash
# Edit files in src/main or src/test
```

### 2. Rebuild
```bash
mvn clean install
```

### 3. Test Changes
```bash
mvn test
```

### 4. Run Application
```bash
mvn spring-boot:run
```

### 5. Test API
```bash
curl http://localhost:8080/api/products
```

## Performance Tuning

### Increase Build Speed
```bash
# Skip tests during build
mvn clean install -DskipTests

# Use parallel builds
mvn clean install -T 1C
```

### Maven Settings
Edit `~/.m2/settings.xml`:
```xml
<settings>
  <servers>
    <server>
      <id>central</id>
      <username>...</username>
    </server>
  </servers>
</settings>
```

## Continuous Integration

### GitHub Actions Example
```yaml
name: Build

on: [push, pull_request]

jobs:
  build:
    runs-on: ubuntu-latest
    steps:
      - uses: actions/checkout@v2
      - uses: actions/setup-java@v2
        with:
          java-version: 17
      - run: mvn clean install
```

## Next Steps

1. ✅ Build and run the application
2. ✅ Access API at `http://localhost:8080/api`
3. ✅ Register a user via `/auth/register`
4. ✅ Login and get JWT token
5. ✅ Browse products via `/products`
6. ✅ Test cart operations
7. ✅ Create orders
8. ✅ Process payments
9. ✅ See API_TESTING_GUIDE.md for detailed examples

## Support

If you encounter issues:
1. Check this setup guide
2. Review TROUBLESHOOTING section
3. Check application logs (in console)
4. Verify all prerequisites are installed
5. See API_TESTING_GUIDE.md

---

**Now you're ready to develop!**

Start with: `mvn spring-boot:run`
