# Student Course Management System – Backend

A Spring Boot REST API for managing students and courses with JWT-based authentication and role-based authorization.

## Features
- User registration & login
- JWT authentication
- Role-based access (ADMIN / USER)
- Student management
- Course management only access for ADMIN role
- Secure REST APIs

## Tech Stack
- Java
- Spring Boot
- Spring Security
- JWT (JJWT)
- Hibernate / JPA
- PostgreSQL
- Maven

## Security Flow
1. User logs in with credentials
2. Server validates user
3. JWT token is generated
4. Client sends token in Authorization header
5. JwtFilter validates token for every request

## Configuration
This project uses environment variables for sensitive data.

Required variables:
- DB_URL
- DB_USERNAME
- DB_PASSWORD
- JWT_SECRET

Use `application.properties.example` as reference.

## Run Locally
```bash
mvn spring-boot:run

