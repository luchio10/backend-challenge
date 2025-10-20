# 🚀 E-Commerce Backend API

> A production-ready Spring Boot REST API with JWT authentication, hybrid database architecture (PostgreSQL + MongoDB), and comprehensive CRUD operations.

[![Java](https://img.shields.io/badge/Java-17-orange.svg)](https://www.oracle.com/java/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.5.6-brightgreen.svg)](https://spring.io/projects/spring-boot)
[![PostgreSQL](https://img.shields.io/badge/PostgreSQL-16-blue.svg)](https://www.postgresql.org/)
[![MongoDB](https://img.shields.io/badge/MongoDB-7.0-green.svg)](https://www.mongodb.com/)
[![License](https://img.shields.io/badge/license-MIT-blue.svg)](LICENSE)

---

## 📋 Table of Contents

- [Overview](#-overview)
- [Features](#-features)
- [Architecture](#-architecture)
- [Technologies](#-technologies)
- [Database Design](#-database-design)
- [Prerequisites](#-prerequisites)
- [Installation](#-installation)
- [Configuration](#-configuration)
- [Running the Application](#-running-the-application)
- [API Documentation](#-api-documentation)
  - [Authentication Endpoints](#1-authentication-endpoints-public)
  - [User Endpoints](#2-user-endpoints-protected)
  - [Product Endpoints](#3-product-endpoints-protected)
  - [Cart Endpoints](#4-cart-endpoints-protected)
- [Security](#-security)
- [Testing](#-testing)
- [Project Structure](#-project-structure)
- [Contributing](#-contributing)

---

## 🎯 Overview

This is a **full-stack backend API** for an e-commerce platform built with **Spring Boot 3.5.6**. It demonstrates modern backend development practices including:

- ✅ **RESTful API design** with Spring MVC
- ✅ **JWT-based authentication** with Spring Security
- ✅ **Hybrid database architecture** (PostgreSQL for relational data, MongoDB for document data)
- ✅ **Full CRUD operations** for multiple entities
- ✅ **Password encryption** with BCrypt
- ✅ **CORS configuration** for frontend integration
- ✅ **Production-ready monitoring** with Spring Boot Actuator

### Use Cases

- **User Management**: Registration, authentication, profile management
- **Product Catalog**: Create, read, update, delete products with search capabilities
- **Shopping Cart**: Real-time cart management with stock validation
- **Security**: Role-based access control with JWT tokens

---

## ✨ Features

### 🔐 Authentication & Security

- JWT token-based authentication (24-hour expiration)
- BCrypt password encryption
- Automatic password migration for existing users
- Secure password change with current password verification
- Admin password reset functionality
- Custom claims in JWT (userId, name, email)

### 👤 User Management

- User registration and login
- Profile management (CRUD operations)
- Email uniqueness validation
- Search users by name or email
- User count and existence check

### 🛍️ Product Management

- Full CRUD operations for products
- Search by category, name, or price range
- User-product relationship (one-to-many)
- Stock management
- Product count by user

### 🛒 Shopping Cart

- Add/remove items with quantity control
- Automatic stock validation
- Product price snapshot (denormalization)
- Cart total calculation
- Clear cart functionality
- MongoDB for high-performance operations

### 📊 Monitoring & Health

- Spring Boot Actuator endpoints
- Health checks for databases
- Application metrics
- Environment information

---

## 🏗️ Architecture

### System Architecture

```
┌─────────────────────────────────────────────────────────────┐
│                        Frontend                              │
│              (React, Vue, Angular, etc.)                     │
└────────────────────┬────────────────────────────────────────┘
                     │ HTTP/REST
                     │ Authorization: Bearer <JWT>
                     ↓
┌─────────────────────────────────────────────────────────────┐
│                   Spring Boot Application                    │
│                      (Port 8080)                             │
│                                                              │
│  ┌────────────────────────────────────────────────────┐    │
│  │            Security Layer                          │    │
│  │  - JwtAuthenticationFilter                        │    │
│  │  - SecurityConfig                                 │    │
│  │  - CustomUserDetailsService                       │    │
│  └────────────────────────────────────────────────────┘    │
│                         ↓                                    │
│  ┌────────────────────────────────────────────────────┐    │
│  │            Controllers (REST API)                  │    │
│  │  - AuthController                                  │    │
│  │  - UserController                                  │    │
│  │  - ProductController                               │    │
│  │  - CartController                                  │    │
│  └────────────────────────────────────────────────────┘    │
│                         ↓                                    │
│  ┌────────────────────────────────────────────────────┐    │
│  │            Services (Business Logic)               │    │
│  │  - AuthService                                     │    │
│  │  - UserService                                     │    │
│  │  - ProductService                                  │    │
│  │  - CartService                                     │    │
│  └────────────────────────────────────────────────────┘    │
│                         ↓                                    │
│  ┌────────────────────────────────────────────────────┐    │
│  │            Repositories (Data Access)              │    │
│  │  - UserRepository (JPA)                            │    │
│  │  - ProductRepository (JPA)                         │    │
│  │  - CartRepository (MongoDB)                        │    │
│  └────────────────────────────────────────────────────┘    │
└────────────────────┬─────────────────┬──────────────────────┘
                     │                 │
                     ↓                 ↓
        ┌────────────────────┐   ┌──────────────────┐
        │    PostgreSQL      │   │     MongoDB      │
        │  (localhost:5432)  │   │ (localhost:27017)│
        │                    │   │                  │
        │  - users           │   │  - shopping_carts│
        │  - products        │   │                  │
        └────────────────────┘   └──────────────────┘
```

### Layered Architecture

```
┌─────────────────────────────────────────────────────────┐
│                   Presentation Layer                     │
│              (REST Controllers + DTOs)                   │
│  - Handles HTTP requests/responses                      │
│  - Validates input data                                 │
│  - Maps DTOs to domain models                           │
└────────────────────┬────────────────────────────────────┘
                     ↓
┌─────────────────────────────────────────────────────────┐
│                   Business Layer                         │
│                    (Services)                           │
│  - Business logic and rules                             │
│  - Transaction management                               │
│  - Validation and error handling                        │
└────────────────────┬────────────────────────────────────┘
                     ↓
┌─────────────────────────────────────────────────────────┐
│                   Persistence Layer                      │
│                   (Repositories)                        │
│  - Data access abstraction                              │
│  - Query methods                                        │
│  - JPA (PostgreSQL) & MongoDB operations                │
└────────────────────┬────────────────────────────────────┘
                     ↓
┌─────────────────────────────────────────────────────────┐
│                   Database Layer                         │
│              PostgreSQL & MongoDB                        │
└─────────────────────────────────────────────────────────┘
```

---

## 🛠️ Technologies

### Backend Framework

- **Spring Boot 3.5.6** - Application framework
- **Spring Web** - RESTful web services
- **Spring Data JPA** - PostgreSQL ORM with Hibernate
- **Spring Data MongoDB** - MongoDB integration
- **Spring Security 6** - Authentication and authorization
- **Spring Boot Actuator** - Production monitoring

### Security

- **JWT (JSON Web Tokens)** - Stateless authentication
  - `jjwt-api 0.12.3` - JWT creation and parsing
  - `jjwt-impl 0.12.3` - JWT implementation
  - `jjwt-jackson 0.12.3` - JSON serialization
- **BCrypt** - Password hashing

### Databases

- **PostgreSQL 16** - Relational database
  - Users management
  - Product catalog
  - Relational integrity (foreign keys)
- **MongoDB 7.0** - Document database
  - Shopping carts
  - High-performance operations
  - Flexible schema

### Development Tools

- **Lombok** - Reduces boilerplate code
- **Maven** - Dependency management and build tool
- **Java 17** - Programming language

### Database Drivers

- **PostgreSQL JDBC Driver** - PostgreSQL connectivity
- **MongoDB Java Driver** - MongoDB connectivity (via Spring Data)

---

## 💾 Database Design

### PostgreSQL Schema (Relational Data)

#### Users Table

```sql
CREATE TABLE users (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,  -- BCrypt hashed
    created_date TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_date TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX idx_users_email ON users(email);
```

#### Products Table

```sql
CREATE TABLE products (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(200) NOT NULL,
    description TEXT,
    price DECIMAL(10, 2) NOT NULL,
    stock INTEGER NOT NULL DEFAULT 0,
    category VARCHAR(100),
    image_url VARCHAR(500),
    created_date TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_date TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    user_id BIGINT NOT NULL,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);

CREATE INDEX idx_products_user_id ON products(user_id);
CREATE INDEX idx_products_category ON products(category);
CREATE INDEX idx_products_price ON products(price);
```

**Relationship:**

- **User** `1:N` **Product** (One user can have many products)
- Foreign key constraint ensures referential integrity
- Cascade delete: When user is deleted, all their products are deleted

### MongoDB Schema (Document Data)

#### Shopping Carts Collection

```javascript
// Collection: shopping_carts
{
  "_id": ObjectId("507f1f77bcf86cd799439011"),
  "userId": 1,  // Reference to PostgreSQL users.id
  "items": [
    {
      "productId": 5,  // Reference to PostgreSQL products.id
      "productName": "Laptop HP",  // Denormalized for performance
      "quantity": 2,
      "price": 999.99,  // Price snapshot
      "imageUrl": "https://example.com/laptop.jpg",
      "addedAt": ISODate("2025-10-19T10:30:00Z")
    },
    {
      "productId": 12,
      "productName": "Mouse Logitech",
      "quantity": 1,
      "price": 29.99,
      "imageUrl": "https://example.com/mouse.jpg",
      "addedAt": ISODate("2025-10-19T11:00:00Z")
    }
  ],
  "createdDate": ISODate("2025-10-19T10:00:00Z"),
  "updatedDate": ISODate("2025-10-19T11:00:00Z")
}
```

**Indexes:**

```javascript
db.shopping_carts.createIndex({ userId: 1 }, { unique: true });
db.shopping_carts.createIndex({ "items.productId": 1 });
```

**Design Decisions:**

- **userId** as unique index (one cart per user)
- **Embedded documents** for cart items (better read performance)
- **Denormalized product data** (name, price, imageUrl) for:
  - Faster reads (no joins needed)
  - Price snapshot at time of adding to cart
  - Reduced database queries

### Hybrid Architecture Benefits

| Aspect            | PostgreSQL                      | MongoDB                           |
| ----------------- | ------------------------------- | --------------------------------- |
| **Data Type**     | Structured, relational          | Semi-structured, documents        |
| **Use Case**      | Users, Products (stable schema) | Shopping Carts (frequent updates) |
| **Relationships** | Foreign keys, JOINs             | References + Denormalization      |
| **Transactions**  | ACID compliant                  | High throughput                   |
| **Queries**       | Complex SQL queries             | Fast document lookups             |
| **Scaling**       | Vertical                        | Horizontal (sharding)             |

---

## 📦 Prerequisites

Before running this application, ensure you have:

- ✅ **Java 17** or higher
- ✅ **Maven 3.6+**
- ✅ **PostgreSQL 16** (running on `localhost:5432`)
- ✅ **MongoDB 7.0** (running on `localhost:27017`)
- ✅ **Git** (for cloning the repository)

### Check Installations

```bash
# Check Java version
java -version
# Output: openjdk version "17.0.x" or higher

# Check Maven version
mvn -version
# Output: Apache Maven 3.6.x or higher

# Check PostgreSQL
psql --version
# Output: psql (PostgreSQL) 16.x

# Check MongoDB
mongosh --version
# Output: 2.x.x
```

---

## 📥 Installation

### 1. Clone the Repository

```bash
git clone https://github.com/yourusername/backend-challenge.git
cd backend-challenge/backend
```

### 2. Setup PostgreSQL Database

```bash
# Connect to PostgreSQL
psql -U postgres

# Create database
CREATE DATABASE challenge_db;

# Exit psql
\q
```

The application will automatically create tables on startup using Hibernate's `ddl-auto=update`.

### 3. Setup MongoDB Database

MongoDB database will be created automatically when the application starts.

**Optional: Start MongoDB with Docker**

```bash
docker run -d \
  --name mongodb \
  -p 27017:27017 \
  mongo:7.0
```

### 4. Install Dependencies

```bash
mvn clean install
```

This will download all required dependencies and build the project.

---

## ⚙️ Configuration

### Application Properties

Edit `src/main/resources/application.properties`:

```properties
# ========================================
# Server Configuration
# ========================================
server.port=8080
spring.application.name=backend

# ========================================
# PostgreSQL Configuration
# ========================================
spring.datasource.url=jdbc:postgresql://localhost:5432/challenge_db
spring.datasource.username=postgres
spring.datasource.password=postgres
spring.datasource.driver-class-name=org.postgresql.Driver

# JPA/Hibernate Configuration
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true

# Connection Pool (HikariCP)
spring.datasource.hikari.connection-timeout=20000
spring.datasource.hikari.maximum-pool-size=5
spring.datasource.hikari.minimum-idle=1
spring.datasource.hikari.idle-timeout=300000

# ========================================
# MongoDB Configuration
# ========================================
spring.data.mongodb.uri=mongodb://localhost:27017/challenge_db

# ========================================
# JWT Configuration
# ========================================
jwt.secret=MySecretKeyForJWTTokenGenerationAndValidation2024ChallengeSuperSecure
jwt.expiration=86400000  # 24 hours in milliseconds

# ========================================
# Spring Boot Actuator
# ========================================
management.endpoints.web.exposure.include=*
management.endpoint.health.show-details=always
management.endpoints.web.base-path=/actuator

# ========================================
# Application Info
# ========================================
info.app.name=Backend Challenge
info.app.description=E-Commerce Backend API
info.app.version=1.0.0

# ========================================
# Logging
# ========================================
logging.level.org.hibernate.SQL=DEBUG
logging.level.com.zaxxer.hikari=DEBUG
```

### Environment Variables (Production)

For production, use environment variables instead of hardcoded values:

```bash
export DB_URL=jdbc:postgresql://your-db-host:5432/challenge_db
export DB_USERNAME=your_username
export DB_PASSWORD=your_password
export MONGO_URI=mongodb://your-mongo-host:27017/challenge_db
export JWT_SECRET=your-super-secret-key-at-least-256-bits
```

Then update `application.properties`:

```properties
spring.datasource.url=${DB_URL}
spring.datasource.username=${DB_USERNAME}
spring.datasource.password=${DB_PASSWORD}
spring.data.mongodb.uri=${MONGO_URI}
jwt.secret=${JWT_SECRET}
```

---

## 🚀 Running the Application

### Option 1: Using Maven

```bash
# Run directly
mvn spring-boot:run

# Or build and run JAR
mvn clean package
java -jar target/backend-0.0.1-SNAPSHOT.jar
```

### Option 2: Using IDE (IntelliJ IDEA / Eclipse)

1. Open the project in your IDE
2. Navigate to `src/main/java/com/challenge/backend/BackendApplication.java`
3. Right-click and select **"Run BackendApplication"**

### Option 3: Using Docker (Optional)

```dockerfile
# Dockerfile
FROM openjdk:17-jdk-slim
WORKDIR /app
COPY target/backend-0.0.1-SNAPSHOT.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
```

```bash
# Build Docker image
docker build -t backend-api .

# Run container
docker run -p 8080:8080 \
  -e DB_URL=jdbc:postgresql://host.docker.internal:5432/challenge_db \
  -e MONGO_URI=mongodb://host.docker.internal:27017/challenge_db \
  backend-api
```

### Verify Application is Running

```bash
# Check health endpoint
curl http://localhost:8080/actuator/health

# Expected response:
{
  "status": "UP",
  "components": {
    "db": { "status": "UP" },
    "mongo": { "status": "UP" },
    "ping": { "status": "UP" }
  }
}
```

---

## 📚 API Documentation

### Base URL

```
http://localhost:8080/api
```

### Authentication

Most endpoints require a JWT token in the `Authorization` header:

```
Authorization: Bearer <your_jwt_token>
```

**Exception:** Authentication endpoints (`/api/auth/**`) are public.

---

## 1️⃣ Authentication Endpoints (Public)

### Register a New User

**POST** `/api/auth/register`

**Description:** Creates a new user account and returns a JWT token.

**Request Body:**

```json
{
  "name": "John Doe",
  "email": "john.doe@example.com",
  "password": "securePassword123"
}
```

**Response:** `200 OK`

```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "type": "Bearer",
  "userId": 11,
  "email": "john.doe@example.com",
  "name": "John Doe"
}
```

**Error Responses:**

- `400 Bad Request` - Email already registered

**Example:**

```bash
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "name": "John Doe",
    "email": "john.doe@example.com",
    "password": "securePassword123"
  }'
```

---

### Login

**POST** `/api/auth/login`

**Description:** Authenticates a user and returns a JWT token.

**Request Body:**

```json
{
  "email": "john.doe@example.com",
  "password": "securePassword123"
}
```

**Response:** `200 OK`

```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "type": "Bearer",
  "userId": 11,
  "email": "john.doe@example.com",
  "name": "John Doe"
}
```

**Token Payload (decoded):**

```json
{
  "sub": "john.doe@example.com",
  "name": "John Doe",
  "userId": 11,
  "iat": 1729345200,
  "exp": 1729431600
}
```

**Error Responses:**

- `401 Unauthorized` - Invalid credentials

**Example:**

```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "john.doe@example.com",
    "password": "securePassword123"
  }'
```

---

## 2️⃣ User Endpoints (Protected)

All user endpoints require JWT authentication.

### Get All Users

**GET** `/api/users`

**Description:** Retrieves a list of all users.

**Headers:**

```
Authorization: Bearer <token>
```

**Response:** `200 OK`

```json
[
  {
    "id": 1,
    "name": "Juan Pérez",
    "email": "juan.perez@email.com",
    "createdDate": "2025-10-19T10:00:00",
    "updatedDate": "2025-10-19T10:00:00"
  },
  {
    "id": 2,
    "name": "María García",
    "email": "maria.garcia@email.com",
    "createdDate": "2025-10-19T10:05:00",
    "updatedDate": "2025-10-19T10:05:00"
  }
]
```

**Note:** Password field is excluded from responses.

**Example:**

```bash
curl -X GET http://localhost:8080/api/users \
  -H "Authorization: Bearer <your_token>"
```

---

### Get User by ID

**GET** `/api/users/{id}`

**Description:** Retrieves a specific user by ID.

**Path Parameters:**

- `id` (Long) - User ID

**Response:** `200 OK`

```json
{
  "id": 1,
  "name": "Juan Pérez",
  "email": "juan.perez@email.com",
  "createdDate": "2025-10-19T10:00:00",
  "updatedDate": "2025-10-19T10:00:00",
  "products": [
    {
      "id": 5,
      "name": "Laptop HP",
      "price": 999.99,
      "stock": 10
    }
  ]
}
```

**Error Responses:**

- `404 Not Found` - User not found

---

### Get User by Email

**GET** `/api/users/email/{email}`

**Description:** Retrieves a user by email address.

**Path Parameters:**

- `email` (String) - User email

**Response:** `200 OK`

```json
{
  "id": 1,
  "name": "Juan Pérez",
  "email": "juan.perez@email.com",
  "createdDate": "2025-10-19T10:00:00",
  "updatedDate": "2025-10-19T10:00:00"
}
```

---

### Create User

**POST** `/api/users`

**Description:** Creates a new user (alternative to `/auth/register`).

**Request Body:**

```json
{
  "name": "New User",
  "email": "newuser@example.com",
  "password": "password123"
}
```

**Response:** `201 Created`

```json
{
  "id": 12,
  "name": "New User",
  "email": "newuser@example.com",
  "createdDate": "2025-10-19T12:00:00",
  "updatedDate": "2025-10-19T12:00:00"
}
```

---

### Update User

**PUT** `/api/users/{id}`

**Description:** Updates user information.

**Request Body:**

```json
{
  "name": "Juan Pérez Updated",
  "email": "juan.updated@email.com"
}
```

**Response:** `200 OK`

```json
{
  "id": 1,
  "name": "Juan Pérez Updated",
  "email": "juan.updated@email.com",
  "updatedDate": "2025-10-19T14:00:00"
}
```

---

### Partial Update User

**PATCH** `/api/users/{id}`

**Description:** Partially updates user information (only provided fields).

**Request Body:**

```json
{
  "name": "Juan Pérez Modified"
}
```

**Response:** `200 OK`

---

### Delete User

**DELETE** `/api/users/{id}`

**Description:** Deletes a user and all associated products (cascade).

**Response:** `204 No Content`

---

### Change Password

**POST** `/api/users/{id}/change-password`

**Description:** Changes user password (requires current password verification).

**Request Body:**

```json
{
  "currentPassword": "oldPassword123",
  "newPassword": "newSecurePassword456"
}
```

**Response:** `200 OK`

```json
{
  "message": "Password changed successfully"
}
```

**Error Responses:**

- `400 Bad Request` - Current password is incorrect

---

### Reset Password (Admin)

**PUT** `/api/users/{id}/reset-password`

**Description:** Resets user password without verification (admin function).

**Request Body:**

```json
{
  "newPassword": "temporaryPassword123"
}
```

**Response:** `200 OK`

```json
{
  "message": "Password reset successfully"
}
```

---

### Check User Exists

**GET** `/api/users/exists/{id}`

**Description:** Checks if a user exists.

**Response:** `200 OK`

```json
true
```

---

### Count Users

**GET** `/api/users/count`

**Description:** Returns the total number of users.

**Response:** `200 OK`

```json
10
```

---

## 3️⃣ Product Endpoints (Protected)

### Get All Products

**GET** `/api/products`

**Description:** Retrieves all products.

**Response:** `200 OK`

```json
[
  {
    "id": 1,
    "name": "Laptop HP",
    "description": "High-performance laptop",
    "price": 999.99,
    "stock": 10,
    "category": "Electronics",
    "imageUrl": "https://example.com/laptop.jpg",
    "createdDate": "2025-10-19T10:00:00",
    "updatedDate": "2025-10-19T10:00:00",
    "user": {
      "id": 1,
      "name": "Juan Pérez",
      "email": "juan.perez@email.com"
    }
  }
]
```

---

### Get Product by ID

**GET** `/api/products/{id}`

**Description:** Retrieves a specific product.

**Response:** `200 OK`

```json
{
  "id": 1,
  "name": "Laptop HP",
  "description": "High-performance laptop",
  "price": 999.99,
  "stock": 10,
  "category": "Electronics",
  "imageUrl": "https://example.com/laptop.jpg",
  "user": {
    "id": 1,
    "name": "Juan Pérez"
  }
}
```

---

### Get Products by User

**GET** `/api/products/user/{userId}`

**Description:** Retrieves all products belonging to a specific user.

**Response:** `200 OK`

```json
[
  {
    "id": 1,
    "name": "Laptop HP",
    "price": 999.99
  },
  {
    "id": 5,
    "name": "Mouse Logitech",
    "price": 29.99
  }
]
```

---

### Get Products by Category

**GET** `/api/products/category/{category}`

**Description:** Retrieves products by category.

**Path Parameters:**

- `category` (String) - Product category

**Example:** `/api/products/category/Electronics`

---

### Search Products

**GET** `/api/products/search?name={name}`

**Description:** Searches products by name (case-insensitive, partial match).

**Query Parameters:**

- `name` (String) - Product name keyword

**Example:** `/api/products/search?name=laptop`

---

### Get Products by Price Range

**GET** `/api/products/price-range?minPrice={min}&maxPrice={max}`

**Description:** Retrieves products within a price range.

**Query Parameters:**

- `minPrice` (BigDecimal) - Minimum price
- `maxPrice` (BigDecimal) - Maximum price

**Example:** `/api/products/price-range?minPrice=100&maxPrice=1000`

---

### Create Product

**POST** `/api/products`

**Description:** Creates a new product.

**Request Body:**

```json
{
  "name": "Laptop HP Pavilion",
  "description": "15.6 inch, Intel i7, 16GB RAM",
  "price": 999.99,
  "stock": 10,
  "category": "Electronics",
  "imageUrl": "https://example.com/laptop.jpg",
  "userId": 1
}
```

**Response:** `201 Created`

```json
{
  "id": 21,
  "name": "Laptop HP Pavilion",
  "description": "15.6 inch, Intel i7, 16GB RAM",
  "price": 999.99,
  "stock": 10,
  "category": "Electronics",
  "imageUrl": "https://example.com/laptop.jpg",
  "createdDate": "2025-10-19T15:00:00",
  "user": {
    "id": 1,
    "name": "Juan Pérez"
  }
}
```

---

### Create Product for User

**POST** `/api/products/user/{userId}`

**Description:** Creates a product and associates it with a user.

**Request Body:**

```json
{
  "name": "Keyboard Mechanical",
  "description": "RGB backlit",
  "price": 79.99,
  "stock": 25,
  "category": "Accessories"
}
```

---

### Update Product

**PUT** `/api/products/{id}`

**Description:** Updates a product.

**Request Body:**

```json
{
  "name": "Laptop HP Updated",
  "description": "Updated description",
  "price": 899.99,
  "stock": 15,
  "category": "Electronics",
  "imageUrl": "https://example.com/laptop-new.jpg",
  "userId": 1
}
```

**Response:** `200 OK`

---

### Partial Update Product

**PATCH** `/api/products/{id}`

**Description:** Partially updates product (only provided fields).

**Request Body:**

```json
{
  "price": 799.99,
  "stock": 20
}
```

---

### Delete Product

**DELETE** `/api/products/{id}`

**Description:** Deletes a product.

**Response:** `204 No Content`

---

### Delete Products by User

**DELETE** `/api/products/user/{userId}`

**Description:** Deletes all products belonging to a user.

**Response:** `204 No Content`

---

### Count Products

**GET** `/api/products/count`

**Description:** Returns total number of products.

**Response:** `200 OK`

```json
20
```

---

### Count Products by User

**GET** `/api/products/count/user/{userId}`

**Description:** Returns number of products for a specific user.

**Response:** `200 OK`

```json
5
```

---

### Check Product Exists

**GET** `/api/products/exists/{id}`

**Description:** Checks if a product exists.

**Response:** `200 OK`

```json
true
```

---

## 4️⃣ Cart Endpoints (Protected)

### Get Cart

**GET** `/api/carts/user/{userId}`

**Description:** Retrieves the shopping cart for a user.

**Response:** `200 OK`

```json
{
  "id": "507f1f77bcf86cd799439011",
  "userId": 1,
  "items": [
    {
      "productId": 5,
      "productName": "Laptop HP",
      "quantity": 2,
      "price": 999.99,
      "imageUrl": "https://example.com/laptop.jpg",
      "addedAt": "2025-10-19T10:30:00",
      "subtotal": 1999.98
    },
    {
      "productId": 12,
      "productName": "Mouse Logitech",
      "quantity": 1,
      "price": 29.99,
      "imageUrl": "https://example.com/mouse.jpg",
      "addedAt": "2025-10-19T11:00:00",
      "subtotal": 29.99
    }
  ],
  "createdDate": "2025-10-19T10:00:00",
  "updatedDate": "2025-10-19T11:00:00"
}
```

---

### Get Cart Total

**GET** `/api/carts/user/{userId}/total`

**Description:** Calculates the total price of items in the cart.

**Response:** `200 OK`

```json
2029.97
```

---

### Get Cart Items Count

**GET** `/api/carts/user/{userId}/items/count`

**Description:** Returns the number of items in the cart.

**Response:** `200 OK`

```json
3
```

---

### Add Item to Cart

**POST** `/api/carts/user/{userId}/items`

**Description:** Adds a product to the cart or increases quantity if already exists.

**Request Body:**

```json
{
  "productId": 5,
  "quantity": 2
}
```

**Response:** `200 OK`

```json
{
  "id": "507f1f77bcf86cd799439011",
  "userId": 1,
  "items": [
    {
      "productId": 5,
      "productName": "Laptop HP",
      "quantity": 2,
      "price": 999.99,
      "subtotal": 1999.98
    }
  ]
}
```

**Validation:**

- ✅ Product must exist
- ✅ Sufficient stock must be available
- ✅ Price snapshot taken at time of adding

**Error Responses:**

- `404 Not Found` - Product not found
- `400 Bad Request` - Insufficient stock

---

### Update Item Quantity

**PUT** `/api/carts/user/{userId}/items/{productId}`

**Description:** Updates the quantity of a cart item.

**Request Body:**

```json
{
  "quantity": 5
}
```

**Response:** `200 OK`

**Validation:**

- ✅ Quantity must be greater than 0
- ✅ Sufficient stock must be available

---

### Remove Item from Cart

**DELETE** `/api/carts/user/{userId}/items/{productId}`

**Description:** Removes a product from the cart.

**Response:** `204 No Content`

---

### Clear Cart

**DELETE** `/api/carts/user/{userId}`

**Description:** Removes all items from the cart (cart remains).

**Response:** `204 No Content`

---

### Delete Cart

**DELETE** `/api/carts/user/{userId}/delete`

**Description:** Deletes the entire cart (including cart document).

**Response:** `204 No Content`

---

### Check if Cart Has Items

**GET** `/api/carts/user/{userId}/has-items`

**Description:** Checks if the cart contains any items.

**Response:** `200 OK`

```json
true
```

---

## 🔒 Security

### JWT Token Structure

**Header:**

```json
{
  "alg": "HS256",
  "typ": "JWT"
}
```

**Payload (Claims):**

```json
{
  "sub": "john.doe@example.com", // Email (username)
  "name": "John Doe", // User name
  "userId": 11, // User ID
  "iat": 1729345200, // Issued at (timestamp)
  "exp": 1729431600 // Expiration (24 hours)
}
```

**Signature:**

```
HMACSHA256(
  base64UrlEncode(header) + "." +
  base64UrlEncode(payload),
  secret
)
```

### Security Features

✅ **Password Encryption:**

- BCrypt hashing algorithm
- Automatic salt generation
- Irreversible encryption

✅ **JWT Authentication:**

- Stateless authentication
- 24-hour token expiration
- Custom claims (userId, name)
- HS256 signature algorithm

✅ **CORS Configuration:**

- Configured for multiple frontend origins
- Allows credentials (Authorization headers)
- Supports all necessary HTTP methods

✅ **Protected Endpoints:**

- All endpoints except `/api/auth/**` require authentication
- JWT validated on every request
- Automatic 403 Forbidden for invalid/expired tokens

✅ **Input Validation:**

- Email uniqueness validation
- Password strength requirements
- Stock validation before adding to cart
- User existence validation

### Security Best Practices Implemented

1. **Never expose passwords** in API responses
2. **Automatic password migration** for existing users
3. **Current password verification** for password changes
4. **Token-based authentication** (no session cookies)
5. **HTTPS recommended** for production
6. **Environment variables** for sensitive configuration

---

## 🧪 Testing

### Manual Testing with cURL

#### 1. Register and Login

```bash
# Register
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Test User",
    "email": "test@example.com",
    "password": "password123"
  }'

# Save the token from response
TOKEN="<your_token_here>"

# Login
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "test@example.com",
    "password": "password123"
  }'
```

#### 2. Create Product

```bash
curl -X POST http://localhost:8080/api/products \
  -H "Authorization: Bearer $TOKEN" \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Test Product",
    "description": "Test description",
    "price": 99.99,
    "stock": 50,
    "category": "Test Category",
    "userId": 1
  }'
```

#### 3. Add to Cart

```bash
curl -X POST http://localhost:8080/api/carts/user/1/items \
  -H "Authorization: Bearer $TOKEN" \
  -H "Content-Type: application/json" \
  -d '{
    "productId": 1,
    "quantity": 2
  }'
```

#### 4. Get Cart

```bash
curl -X GET http://localhost:8080/api/carts/user/1 \
  -H "Authorization: Bearer $TOKEN"
```

### Test Files

The project includes HTTP test files:

- `auth-endpoints-test.http` - Authentication tests
- `api-endpoints-test.http` - User and Product tests
- `cart-endpoints-test.http` - Shopping cart tests
- `password-endpoints-test.http` - Password management tests

Use these with **REST Client** extension in VS Code or **IntelliJ HTTP Client**.

### Unit Testing (Future Enhancement)

```bash
# Run tests
mvn test

# Run with coverage
mvn clean test jacoco:report
```

---

## 📁 Project Structure

```
backend/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/challenge/backend/
│   │   │       ├── BackendApplication.java          # Main application entry point
│   │   │       ├── config/
│   │   │       │   └── CorsConfig.java              # CORS configuration
│   │   │       ├── controller/
│   │   │       │   ├── AuthController.java          # Authentication endpoints
│   │   │       │   ├── UserController.java          # User CRUD operations
│   │   │       │   ├── ProductController.java       # Product CRUD operations
│   │   │       │   └── CartController.java          # Shopping cart operations
│   │   │       ├── dto/
│   │   │       │   ├── LoginRequest.java            # Login DTO
│   │   │       │   ├── RegisterRequest.java         # Registration DTO
│   │   │       │   ├── AuthResponse.java            # Authentication response
│   │   │       │   ├── ChangePasswordRequest.java   # Password change DTO
│   │   │       │   ├── AddItemRequest.java          # Add cart item DTO
│   │   │       │   └── UpdateQuantityRequest.java   # Update quantity DTO
│   │   │       ├── model/
│   │   │       │   ├── User.java                    # User entity (PostgreSQL)
│   │   │       │   ├── Product.java                 # Product entity (PostgreSQL)
│   │   │       │   ├── Cart.java                    # Cart document (MongoDB)
│   │   │       │   └── CartItem.java                # Cart item (embedded in Cart)
│   │   │       ├── repository/
│   │   │       │   ├── UserRepository.java          # User data access (JPA)
│   │   │       │   ├── ProductRepository.java       # Product data access (JPA)
│   │   │       │   └── CartRepository.java          # Cart data access (MongoDB)
│   │   │       ├── security/
│   │   │       │   ├── SecurityConfig.java          # Spring Security configuration
│   │   │       │   ├── JwtUtil.java                 # JWT token utility
│   │   │       │   ├── JwtAuthenticationFilter.java # JWT filter
│   │   │       │   └── CustomUserDetailsService.java# User details service
│   │   │       ├── service/
│   │   │       │   ├── AuthService.java             # Authentication business logic
│   │   │       │   ├── UserService.java             # User business logic
│   │   │       │   ├── ProductService.java          # Product business logic
│   │   │       │   └── CartService.java             # Cart business logic
│   │   │       └── util/
│   │   │           └── PasswordMigration.java       # Password migration utility
│   │   └── resources/
│   │       ├── application.properties               # Application configuration
│   │       ├── static/                              # Static resources
│   │       └── templates/                           # Templates (if any)
│   └── test/
│       └── java/
│           └── com/challenge/backend/
│               └── BackendApplicationTests.java     # Test class
├── target/                                          # Compiled classes and JAR
├── .mvn/                                            # Maven wrapper
├── mvnw                                             # Maven wrapper script (Unix)
├── mvnw.cmd                                         # Maven wrapper script (Windows)
├── pom.xml                                          # Maven dependencies
├── README.md                                        # This file
├── TECHNICAL-INTERVIEW-ANSWERS.md                   # Technical Q&A documentation
├── JWT-IMPLEMENTATION-GUIDE.md                      # JWT implementation guide
├── JWT-CLAIMS-GUIDE.md                              # JWT claims documentation
├── PASSWORD-MANAGEMENT-GUIDE.md                     # Password management guide
├── DOCKER-SETUP.md                                  # Docker setup instructions
├── auth-endpoints-test.http                         # Authentication test file
├── api-endpoints-test.http                          # API test file
├── cart-endpoints-test.http                         # Cart test file
└── password-endpoints-test.http                     # Password test file
```

### Package Organization

- **config/**: Configuration classes (CORS, Security, etc.)
- **controller/**: REST API endpoints (presentation layer)
- **dto/**: Data Transfer Objects (request/response objects)
- **model/**: Domain entities and documents
- **repository/**: Data access interfaces
- **security/**: Security components (JWT, authentication)
- **service/**: Business logic layer
- **util/**: Utility classes and helpers

---

## 🔌 Dependencies

### Core Dependencies

```xml
<dependencies>
    <!-- Spring Boot Starter Web -->
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-web</artifactId>
    </dependency>

    <!-- Spring Boot Starter Data JPA -->
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-data-jpa</artifactId>
    </dependency>

    <!-- Spring Boot Starter Data MongoDB -->
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-data-mongodb</artifactId>
    </dependency>

    <!-- Spring Boot Starter Security -->
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-security</artifactId>
    </dependency>

    <!-- Spring Boot Actuator -->
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-actuator</artifactId>
    </dependency>

    <!-- PostgreSQL Driver -->
    <dependency>
        <groupId>org.postgresql</groupId>
        <artifactId>postgresql</artifactId>
        <scope>runtime</scope>
    </dependency>

    <!-- JWT Libraries -->
    <dependency>
        <groupId>io.jsonwebtoken</groupId>
        <artifactId>jjwt-api</artifactId>
        <version>0.12.3</version>
    </dependency>
    <dependency>
        <groupId>io.jsonwebtoken</groupId>
        <artifactId>jjwt-impl</artifactId>
        <version>0.12.3</version>
        <scope>runtime</scope>
    </dependency>
    <dependency>
        <groupId>io.jsonwebtoken</groupId>
        <artifactId>jjwt-jackson</artifactId>
        <version>0.12.3</version>
        <scope>runtime</scope>
    </dependency>

    <!-- Lombok -->
    <dependency>
        <groupId>org.projectlombok</groupId>
        <artifactId>lombok</artifactId>
        <optional>true</optional>
    </dependency>

    <!-- Spring Boot Starter Test -->
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-test</artifactId>
        <scope>test</scope>
    </dependency>
</dependencies>
```

### Dependency Graph

```
Spring Boot 3.5.6
├── Spring Web (REST APIs)
├── Spring Data JPA (PostgreSQL ORM)
│   └── Hibernate 6.6.x
├── Spring Data MongoDB (MongoDB integration)
├── Spring Security 6 (Authentication)
│   └── BCrypt (Password hashing)
├── Spring Boot Actuator (Monitoring)
├── JWT (jjwt 0.12.3)
│   ├── jjwt-api
│   ├── jjwt-impl
│   └── jjwt-jackson
├── PostgreSQL Driver (JDBC)
├── MongoDB Driver (via Spring Data)
└── Lombok (Code generation)
```

---

## 🌐 Database Connections

### PostgreSQL Connection

```
Driver: org.postgresql.Driver
URL: jdbc:postgresql://localhost:5432/challenge_db
Username: postgres
Password: postgres
Connection Pool: HikariCP
  - Max Pool Size: 5
  - Min Idle: 1
  - Connection Timeout: 20s
```

**Connection Test:**

```bash
psql -h localhost -p 5432 -U postgres -d challenge_db
```

### MongoDB Connection

```
Driver: MongoDB Java Driver (via Spring Data)
URI: mongodb://localhost:27017/challenge_db
Database: challenge_db
Collections:
  - shopping_carts
```

**Connection Test:**

```bash
mongosh mongodb://localhost:27017/challenge_db
```

### Health Check

```bash
curl http://localhost:8080/actuator/health
```

**Expected Response:**

```json
{
  "status": "UP",
  "components": {
    "db": {
      "status": "UP",
      "details": {
        "database": "PostgreSQL",
        "validationQuery": "isValid()"
      }
    },
    "mongo": {
      "status": "UP",
      "details": {
        "version": "7.0.0"
      }
    },
    "ping": {
      "status": "UP"
    }
  }
}
```

---

## 📊 API Summary

### Endpoint Count

| Category           | Public   | Protected | Total    |
| ------------------ | -------- | --------- | -------- |
| **Authentication** | 2        | 0         | 2        |
| **Users**          | 0        | 11        | 11       |
| **Products**       | 0        | 16        | 16       |
| **Carts**          | 0        | 9         | 9        |
| **Actuator**       | Multiple | 0         | Multiple |
| **TOTAL**          | 2+       | 36        | **38+**  |

### HTTP Methods Distribution

- **GET**: 23 endpoints (read operations)
- **POST**: 8 endpoints (create operations)
- **PUT**: 4 endpoints (full update)
- **PATCH**: 2 endpoints (partial update)
- **DELETE**: 7 endpoints (delete operations)

---

## 🤝 Contributing

Contributions are welcome! Please follow these guidelines:

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

### Code Style

- Follow Java naming conventions
- Use Lombok annotations to reduce boilerplate
- Add JavaDoc comments for public methods
- Write meaningful commit messages

---

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

---

## 👤 Author

**Your Name**

- GitHub: [@yourusername](https://github.com/yourusername)
- LinkedIn: [Your LinkedIn](https://linkedin.com/in/yourprofile)
- Email: your.email@example.com

---

## 🙏 Acknowledgments

- Spring Boot team for the excellent framework
- JWT library (jjwt) for token management
- PostgreSQL and MongoDB communities
- Lombok project for reducing boilerplate code

---

## 📚 Additional Documentation

- [JWT Implementation Guide](JWT-IMPLEMENTATION-GUIDE.md) - Detailed JWT setup
- [JWT Claims Guide](JWT-CLAIMS-GUIDE.md) - Understanding JWT payload
- [Password Management Guide](PASSWORD-MANAGEMENT-GUIDE.md) - Secure password handling
- [Technical Interview Answers](TECHNICAL-INTERVIEW-ANSWERS.md) - Architecture Q&A
- [Docker Setup](DOCKER-SETUP.md) - Docker deployment guide

---

## 🐛 Known Issues

None at the moment. Please report issues on the [GitHub Issues](https://github.com/yourusername/backend-challenge/issues) page.

---

## 🔮 Future Enhancements

- [ ] Role-based access control (ADMIN, USER roles)
- [ ] Refresh tokens for extended sessions
- [ ] Email verification on registration
- [ ] Password reset via email
- [ ] Product reviews and ratings
- [ ] Order management system
- [ ] Payment gateway integration
- [ ] Rate limiting for API endpoints
- [ ] Comprehensive unit and integration tests
- [ ] Swagger/OpenAPI documentation
- [ ] Docker Compose for full stack
- [ ] CI/CD pipeline (GitHub Actions)
- [ ] Kubernetes deployment manifests

---

## 📞 Support

If you have any questions or need help, please:

1. Check the [documentation](docs/)
2. Search [existing issues](https://github.com/yourusername/backend-challenge/issues)
3. Create a [new issue](https://github.com/yourusername/backend-challenge/issues/new)
