# Online Shopping Application Using Java Spring Boot Microservices

## 1. Project Overview

The Online Shopping Application is a microservices-based backend application developed using Java Spring Boot. It consists of independent services to manage users, products, orders, and payments.

The application uses Spring Cloud Netflix Eureka for service registration and discovery and Spring Cloud API Gateway for centralized API routing. MySQL is used for persistent data storage, and Docker Compose is used to containerize and run the application.

## 2. Technologies Used

- Java 21
- Spring Boot 4.0.11
- Spring Cloud
- Spring Cloud Netflix Eureka
- Spring Cloud API Gateway
- Spring Data JPA
- MySQL 8.0
- Maven
- Docker and Docker Compose
- Postman
- Visual Studio Code
- Git and GitHub

## 3. Microservices Architecture

The application consists of six components:

| Component | Port | Responsibility |
|---|---:|---|
| API Gateway | 8085 (host) | Centralized API routing |
| Product Service | 8081 | Product CRUD operations |
| User Service | 8082 | User registration and management |
| Order Service | 8083 | Order management |
| Payment Service | 8084 | Simulated payment management |
| Eureka Server | 8761 | Service registration and discovery |

Refer to the architecture diagram included in this repository.

## 4. Database Design

Each business microservice maintains a separate MySQL database.

- `userdb`
- `productdb`
- `orderdb`
- `paymentdb`

Hibernate automatically creates and updates database tables through Spring Data JPA configuration.

The database creation script is available at:

`database/online_shopping_schema.sql`

## 5. API Endpoints

All business API requests can be accessed through the API Gateway.

Base URL:

`http://localhost:8085`

### Product Service

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/products` | Create product |
| GET | `/api/products` | Get all products |
| GET | `/api/products/{id}` | Get product by ID |
| PUT | `/api/products/{id}` | Update product |
| DELETE | `/api/products/{id}` | Delete product |

### User Service

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/users` | Create user |
| GET | `/api/users` | Get all users |
| GET | `/api/users/{id}` | Get user by ID |
| PUT | `/api/users/{id}` | Update user |
| DELETE | `/api/users/{id}` | Delete user |

### Order Service

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/orders` | Create order |
| GET | `/api/orders` | Get all orders |
| GET | `/api/orders/{id}` | Get order by ID |
| PUT | `/api/orders/{id}` | Update order |
| DELETE | `/api/orders/{id}` | Delete order |

### Payment Service

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/payments` | Create payment record |
| GET | `/api/payments` | Get all payment records |
| GET | `/api/payments/{id}` | Get payment by ID |
| PUT | `/api/payments/{id}` | Update payment |
| DELETE | `/api/payments/{id}` | Delete payment record |

## 6. Running the Application Using Docker

### Prerequisites

- Docker Desktop
- Docker Compose
- Git

### Steps

1. Clone the repository:

   `git clone https://github.com/Anusha7125/Online-Shopping-Microservices.git`

2. Navigate to the project directory:

   `cd Online-Shopping-Microservices`

3. Create a `.env` file by copying `.env.example`.

   On Windows PowerShell:

   `Copy-Item .env.example .env`

4. Open `.env` and configure your MySQL root password.

5. Start all containers:

   `docker compose up -d`

6. Check container status:

   `docker compose ps`

7. View application logs if required:

   `docker compose logs -f`

### Application URLs

- API Gateway: `http://localhost:8085`
- Eureka Dashboard: `http://localhost:8761`

### Stopping the Application

`docker compose down`

To remove containers and the database volume:

`docker compose down -v`

**Warning:** The `-v` option deletes persisted database data.

## 7. Testing Using Postman

All REST APIs were tested using Postman.

CRUD operations were tested for Product, User, Order, and Payment services.

The Postman collection is available in the repository:

`postman_collection.json`

### Importing the Collection

1. Open Postman.
2. Click Import.
3. Select `postman_collection.json`.
4. Open the imported collection.
5. Send requests using the API Gateway base URL.

## 8. Project Features

- Independent Spring Boot microservices.
- RESTful API development.
- CRUD operations for users, products, orders, and payments.
- Separate MySQL databases for business services.
- Service registration and discovery using Eureka.
- Centralized request routing using Spring Cloud API Gateway.
- Docker containerization and orchestration.
- API testing using Postman.

## 9. Future Enhancements

- Implement inter-service communication using OpenFeign.
- Add authentication and authorization using Spring Security.
- Integrate a real payment gateway.
- Implement centralized logging and monitoring.
- Add automated unit and integration testing.

## 10. Limitations

- Payment processing is simulated; no real payment gateway is integrated.
- Order records store user and product IDs without validating them through inter-service calls.
- Authentication and authorization are not implemented.

## 11. Conclusion

This project demonstrates the development and deployment of an online shopping backend using Java Spring Boot Microservices. It provides practical experience in REST API development, database integration, service discovery, API Gateway configuration, Docker containerization, and API testing.

## 12. GitHub Repository

[Online Shopping Microservices](https://github.com/Anusha7125/Online-Shopping-Microservices)