# Auth API – JWT-Based Authentication System

## Overview

Auth API is a secure backend authentication system built using Spring Boot and Spring Security. It provides user registration and login functionality with password hashing and stateless authentication using JSON Web Tokens (JWT).

This project demonstrates industry-standard backend practices including layered architecture, secure credential storage, and token-based authentication for protecting APIs.

---

## Tech Stack

* Java 17
* Spring Boot
* Spring Security
* Spring Data JPA (Hibernate)
* MySQL
* JWT (io.jsonwebtoken)
* Maven

---

## Key Features

* User Registration with secure password hashing (BCrypt)
* User Login with credential verification
* JWT Token Generation on successful login
* Stateless Authentication using JWT
* Custom JWT Authentication Filter
* Protected API endpoints
* Layered Architecture (Controller → Service → Repository → Database)
* DTO-based request handling
* MySQL database integration

---

## Project Structure

```
authapi
 ├── controller        → REST Controllers
 ├── service           → Business logic
 ├── repository        → Database access layer
 ├── entity            → JPA entities
 ├── dto               → Request/Response DTOs
 ├── security          → JWT and security components
 ├── config            → Security configuration
```

---

## Authentication Flow

### Registration Flow

1. Client sends registration request (name, email, password)
2. Password is hashed using BCrypt
3. User is stored in MySQL database
4. Duplicate emails are prevented using unique constraint

---

### Login Flow

1. Client sends email and password
2. Backend retrieves user from database
3. Password is verified using BCrypt
4. JWT token is generated
5. Token is returned to client

---

### Protected API Flow

1. Client sends request with JWT token in header
   Authorization: Bearer <token>

2. JWT Authentication Filter intercepts request

3. Token is validated

4. User identity is extracted

5. SecurityContext is updated

6. Request proceeds to controller

---

## API Endpoints

### 1. Register User

POST /auth/register

Request Body:

```
{
  "name": "Shreya",
  "email": "shreya@gmail.com",
  "password": "password123"
}
```

Response:

```
User registered successfully
```

---

### 2. Login User

POST /auth/login

Request Body:

```
{
  "email": "shreya@gmail.com",
  "password": "password123"
}
```

Response:

```
<JWT Token>
```

---

### 3. Protected Endpoint (Example)

GET /api/hello

Header:

```
Authorization: Bearer <JWT Token>
```

Response:

```
Hello Authenticated User
```

---

## JWT Token Structure

A JWT token consists of three parts:

```
HEADER.PAYLOAD.SIGNATURE
```

### Payload Example

```
{
  "sub": "shreya@gmail.com",
  "iat": 1710000000,
  "exp": 1710003600
}
```

* sub: user identity
* iat: issued time
* exp: expiration time

---

## Security Implementation

### Password Security

* Passwords are hashed using BCrypt before storing in the database
* Plain text passwords are never stored

### Token Security

* JWT tokens are signed using a secret key
* Tokens include expiration time

### API Security

* Public endpoints:

    * /auth/register
    * /auth/login

* All other endpoints require authentication

---

## How to Run the Project

1. Clone the repository
2. Create MySQL database:

   ```
   CREATE DATABASE authdb;
   ```
3. Update application.properties with your database credentials
4. Run the application:

   ```
   mvn spring-boot:run
   ```
5. Test APIs using Postman

---

## Future Enhancements

* Refresh Token mechanism
* Role-Based Access Control (RBAC)
* Global Exception Handling
* Request Validation
* Logging and Monitoring
* Rate Limiting
* OAuth2 Integration (Google Login)
* Deployment using Docker and Cloud platforms

---

## Learning Outcomes

This project demonstrates:

* REST API design using Spring Boot
* Secure password handling with BCrypt
* Stateless authentication using JWT
* Spring Security filter chain
* Layered backend architecture
* Database integration with JPA and Hibernate

---

## Author

Shreya Singh

---

## License

This project is for educational and portfolio purposes.
