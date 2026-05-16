# Role Based Access Control (RBAC) System

A secure Spring Boot backend application implementing **Role-Based Access Control (RBAC)** using **Spring Security** and **JWT Authentication**.

This project allows users to:

* Register and Login
* Generate JWT Tokens
* Access APIs based on Roles
* Secure endpoints using Spring Security

---

# Technologies Used

* Java 17
* Spring Boot
* Spring Security
* JWT (JSON Web Token)
* Spring Data JPA
* MySQL
* Maven
* Lombok

---

# Project Structure

```bash
src/main/java/com/rbac
│
├── config
│   ├── JwtAuthenticationFilter.java
│   ├── JwtService.java
│   └── SecurityConfig.java
│
├── controller
│   ├── AuthController.java
│   └── UserController.java
│
├── dto
│   ├── AuthResponse.java
│   ├── LoginRequest.java
│   └── RegisterRequest.java
│
├── entity
├── repository
├── service
└── RoleBasedAccessControlApplication.java
```

---

# Features

## Authentication

* User Registration
* User Login
* JWT Token Generation
* Secure API Access

## Authorization

* ROLE_ADMIN
* ROLE_USER
* Endpoint level access control

---

# API Endpoints

## Register User

### POST `/auth/register`

```json
{
  "name": "Nikhil",
  "email": "nikhil@gmail.com",
  "password": "123456"
}
```

---

## Login User

### POST `/auth/login`

```json
{
  "email": "nikhil@gmail.com",
  "password": "123456"
}
```

### Response

```json
{
  "token": "your_jwt_token"
}
```

---

## Access Protected API

### GET `/user/profile`

Add JWT token in Header:

```bash
Authorization: Bearer your_jwt_token
```

---

# application.properties

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/rbac_db
spring.datasource.username=root
spring.datasource.password=root

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true

server.port=8080
```

---

# JWT Secret Key

Use a secure 256-bit secret key.

---

# How to Run the Project

## Clone Repository

```bash
git clone https://github.com/your-username/RoleBasedAccessControl.git
```

## Open Project

Import the project into:

* Eclipse
* IntelliJ IDEA
---

## Configure Database

Create MySQL database:

```sql
CREATE DATABASE rbac_db;
```

Update database credentials inside:

```properties
application.properties
```

---

## Run Application

Using Maven:

```bash
mvn spring-boot:run
```

Or run:

```bash
RoleBasedAccessControlApplication.java
```

---

# Testing with Postman

## Register

```http
POST http://localhost:8080/auth/register
```

## Login

```http
POST http://localhost:8080/auth/login
```

## Protected API

```http
GET http://localhost:8080/user/profile
```

Add Header:

```bash
Authorization: Bearer your_token
```

---

# Security Flow

1. User Registers
2. User Logs In
3. JWT Token Generated
4. Client Stores Token
5. Token Sent in Authorization Header
6. Spring Security Validates Token
7. Access Granted Based on Role
---
# License

This project is developed for learning and educational purposes.
