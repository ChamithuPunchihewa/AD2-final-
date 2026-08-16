# Smart Parking Management System (SPMS)

## Overview
The Smart Parking Management System (SPMS) is a cloud-native, microservice-based platform. The system is designed to offer real-time management and monitoring of parking spaces while allowing users to easily locate, reserve, and pay for parking.

## Architecture
The system is built using Spring Boot Microservices. It includes:
- **Config Server (Port 8888):** Centralized configuration management.
- **Eureka Server (Port 8761):** Service registry and discovery.
- **API Gateway (Port 8080):** Single entry point routing requests to microservices.
- **User Service (Port 8081):** Manages users and authentication.
- **Vehicle Service (Port 8082):** Manages vehicles and tracks entry/exit.
- **Parking Space Service (Port 8083):** Manages spaces and reservations.
- **Payment Service (Port 8084):** Mocks payment processing and receipts.

## Technologies
- Java 21
- Spring Boot 3.2.x
- Spring Cloud 2023.0.x
- PostgreSQL
- Docker & Docker Compose
- Maven

## How to Run

1. **Start the Databases**
   Run the following command in the root directory to start the PostgreSQL containers:
   ```bash
   docker-compose up -d
   ```

2. **Start the Microservices (in order)**
   Open the project in IntelliJ IDEA and run the main classes in the following sequence:
   1. `ConfigServerApplication`
   2. `EurekaServerApplication`
   3. `ApiGatewayApplication`
   4. `UserServiceApplication`
   5. `VehicleServiceApplication`
   6. `ParkingServiceApplication`
   7. `PaymentServiceApplication`

## Resources

- [Postman Collection](./postman_collection.json)
- ![Eureka Dashboard](./docs/screenshots/eureka_dashboard.png)
