# Online Shopping Application Using Java Spring Boot Microservices

## 1. Project Overview

The Online Shopping Application is a backend application developed using Java Spring Boot Microservices architecture. It consists of independent services for managing users, products, orders, and payments.

Each service has its own database and communicates through REST APIs. Eureka provides service discovery, while Spring Cloud API Gateway provides a centralized entry point for accessing the services.

The application is containerized using Docker and Docker Compose for simplified deployment.

## 2. Technologies Used

- **Programming Language:** Java 21
- **Framework:** Spring Boot
- **Microservices:** Spring Cloud
- **Service Discovery:** Netflix Eureka
- **API Gateway:** Spring Cloud Gateway
- **Database:** MySQL 8
- **ORM:** Spring Data JPA, Hibernate
- **Build Tool:** Maven
- **API Testing:** Postman
- **Containerization:** Docker, Docker Compose
- **IDE:** Visual Studio Code

## 3. Project Architecture

The application consists of six main components:

| Component | Port | Description |
|---|---:|---|
| Product Service | 8081 | Product management |
| User Service | 8082 | User management |
| Order Service | 8083 | Order management |
| Payment Service | 8084 | Simulated payment management |
| Discovery Server | 8761 | Service registration and discovery |
| API Gateway | 8080 / 8085 | Centralized API routing |

**Port clarification:**
- When running locally, API Gateway uses port 8080.
- In Docker, host port 8085 maps to container port 8080.

## 4. Database Design

The application uses four separate MySQL databases:

- `userdb` – Stores user information.
- `productdb` – Stores product details.
- `orderdb` – Stores order information.
- `paymentdb` – Stores payment records.

The database initialization script is available at:

`database/online_shopping_schema.sql`

Hibernate automatically creates or updates the service tables using the configured JPA settings.

## 5. REST API Endpoints

All business services support CRUD operations.

### Product Service

Base URL: `/api/products`

- POST `/api/products` – Create a product
- GET `/api/products` – Retrieve all products
- GET `/api/products/{id}` – Retrieve a product by ID
- PUT `/api/products/{id}` – Update a product
- DELETE `/api/products/{id}` – Delete a product

### User Service

Base URL: `/api/users`

- POST `/api/users` – Register a user
- GET `/api/users` – Retrieve all users
- GET `/api/users/{id}` – Retrieve a user by ID
- PUT `/api/users/{id}` – Update user details
- DELETE `/api/users/{id}` – Delete a user

### Order Service

Base URL: `/api/orders`

- POST `/api/orders` – Create an order
- GET `/api/orders` – Retrieve all orders
- GET `/api/orders/{id}` – Retrieve an order by ID
- PUT `/api/orders/{id}` – Update an order
- DELETE `/api/orders/{id}` – Delete an order

### Payment Service

Base URL: `/api/payments`

- POST `/api/payments` – Create a payment record
- GET `/api/payments` – Retrieve all payment records
- GET `/api/payments/{id}` – Retrieve a payment by ID
- PUT `/api/payments/{id}` – Update payment details
- DELETE `/api/payments/{id}` – Delete a payment record

**Note:** Payment processing is simulated. No real payment gateway or financial transaction is involved.

## 6. How to Run the Application

### Prerequisites

- JDK 21
- Maven 3.9+
- MySQL 8.0
- Docker Desktop
- Visual Studio Code

### Option 1: Run Using Docker Compose (Recommended)

1. Clone the repository:

   `git clone https://github.com/Anusha7125/Online-Shopping-Microservices.git`

2. Navigate to the project directory:

   `cd Online-Shopping-Microservices`

3. Create the environment file:

   `Copy-Item .env.example .env`

4. Configure the MySQL root password in `.env`.

5. Start all containers:

   `docker compose up -d`

6. Check container status:

   `docker compose ps`

7. View application logs:

   `docker compose logs -f`

### Application URLs

- API Gateway: `http://localhost:8085`
- Eureka Dashboard: `http://localhost:8761`

### Stop the Application

`docker compose down`

To remove containers and the associated database volume:

`docker compose down -v`

**Warning:** The `-v` option deletes the persisted MySQL database volume.

### Option 2: Run Services Locally

1. Start the MySQL server.
2. Execute `database/online_shopping_schema.sql` to create the databases.
3. Configure the database credentials through the `DB_PASSWORD` environment variable for each service.
4. Start the Discovery Server on port 8761.
5. Start Product Service on port 8081.
6. Start User Service on port 8082.
7. Start Order Service on port 8083.
8. Start Payment Service on port 8084.
9. Start API Gateway on port 8080.

## 7. Testing

The REST APIs were tested using Postman.

CRUD operations were tested for all four business services. The API Gateway endpoints were also tested to verify centralized request routing.

A Postman collection containing 20 API requests is included in the repository:

`postman_collection.json`

To test the APIs:

1. Open Postman.
2. Import `postman_collection.json`.
3. Start the application.
4. Execute the requests for each service.

## 8. Key Features

- Independent microservices architecture.
- RESTful API development.
- CRUD operations for users, products, orders, and payments.
- Separate MySQL databases for each business service.
- Service registration and discovery using Netflix Eureka.
- Centralized request routing through Spring Cloud API Gateway.
- API testing using Postman.
- Containerized deployment using Docker and Docker Compose.

## 9. Current Limitations

- Payment functionality is simulated and does not process real transactions.
- Order Service stores user and product IDs without validating them through calls to the respective services.
- Authentication and authorization are not implemented.
- User passwords are not securely hashed in the current demonstration version.

## 10. Future Enhancements

- Implement inter-service communication using OpenFeign.
- Add authentication and authorization using Spring Security.
- Integrate a real payment gateway.
- Implement centralized logging and monitoring.
- Add automated unit and integration tests.
- Enhance container orchestration and deployment configuration.

## 11. Conclusion

This project demonstrates the development of an online shopping backend using Java Spring Boot Microservices. It provides practical experience in REST API development, database integration, service discovery, API Gateway configuration, Postman testing, and Docker-based deployment.

## GitHub Repository

[Online Shopping Microservices – GitHub](https://github.com/Anusha7125/Online-Shopping-Microservices)