# Online Shopping Application Using Java Spring Boot Microservices

## 1. Project Overview

The Online Shopping Application is a microservices-based application developed using Java Spring Boot. It is divided into independent services for managing users, products, orders, and payments.

The application uses Spring Cloud Netflix Eureka for service registration and discovery and Spring Cloud API Gateway to route client requests to the appropriate services.

## 2. Technologies Used

- Java 21
- Spring Boot 4.0.11
- Spring Cloud
- Spring Cloud Netflix Eureka
- Spring Cloud API Gateway
- MySQL 8.0
- Spring Data JPA
- Maven
- Postman
- Visual Studio Code

## 3. Microservices Architecture

The application consists of six components:

| Service | Port | Responsibility |
|---|---:|---|
| API Gateway | 8080 | Routes client requests |
| Product Service | 8081 | Product CRUD operations |
| User Service | 8082 | User CRUD operations |
| Order Service | 8083 | Order CRUD operations |
| Payment Service | 8084 | Payment record management |
| Eureka Server | 8761 | Service registration and discovery |

## 4. Database Design

Each microservice uses its own MySQL database.

- userdb
- productdb
- orderdb
- paymentdb

Hibernate automatically creates and updates tables using JPA configuration.

## 5. API Endpoints

All requests can be accessed through the API Gateway.

**Product Service**
- GET `/api/products`
- GET `/api/products/{id}`
- POST `/api/products`
- PUT `/api/products/{id}`
- DELETE `/api/products/{id}`

**User Service**
- GET `/api/users`
- GET `/api/users/{id}`
- POST `/api/users`
- PUT `/api/users/{id}`
- DELETE `/api/users/{id}`

**Order Service**
- GET `/api/orders`
- GET `/api/orders/{id}`
- POST `/api/orders`
- PUT `/api/orders/{id}`
- DELETE `/api/orders/{id}`

**Payment Service**
- GET `/api/payments`
- GET `/api/payments/{id}`
- POST `/api/payments`
- PUT `/api/payments/{id}`
- DELETE `/api/payments/{id}`

## 6. How to Run the Application

### Prerequisites
- JDK 21
- Maven 3.9+
- MySQL 8.0
- Visual Studio Code

### Steps

1. Start the MySQL server.
2. Create the four databases using `online_shopping_schema.sql`.
3. Configure MySQL credentials in each service's `application.properties`.
4. Start the Eureka Discovery Server on port 8761.
5. Start Product Service on port 8081.
6. Start User Service on port 8082.
7. Start Order Service on port 8083.
8. Start Payment Service on port 8084.
9. Start API Gateway on port 8080.

### Eureka Dashboard

Open the following URL in your browser:

`http://localhost:8761`

Registered services can be monitored through the dashboard.

## 7. Testing

The REST APIs were tested using Postman.

CRUD operations were tested for all four business services. API Gateway endpoints were also tested, and successful HTTP 200 responses were received for GET requests.

## 8. Project Features

- Independent microservices architecture
- RESTful API development
- CRUD operations
- Separate databases for each service
- Service registration and discovery using Eureka
- Centralized request routing through API Gateway
- API testing using Postman

## 9. Future Enhancements

- Implement inter-service communication using OpenFeign.
- Add authentication and authorization using Spring Security.
- Integrate a real payment gateway.
- Add Docker and Docker Compose support.
- Implement centralized logging and monitoring.

## 10. Conclusion

This project demonstrates the development of an online shopping application using Java Spring Boot Microservices. It provides practical experience in REST APIs, database integration, service discovery, API Gateway configuration, and microservices architecture.