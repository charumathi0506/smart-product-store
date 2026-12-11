# Smart Product Store

A microservices-based product store application built using **Java, Spring Boot, and Spring Cloud**.

This project demonstrates how multiple independent microservices communicate through an API Gateway, register with a Eureka Server, and use resilience and traffic-management techniques.

## Architecture

The application consists of four main components:

1. **Eureka Server** – Provides service discovery and registration.
2. **API Gateway** – Acts as the single entry point for incoming client requests and routes them to the appropriate services.
3. **Product Service** – Handles product-related operations.
4. **Inventory Service** – Handles inventory-related operations.

## Technologies Used

- Java
- Spring Boot
- Spring Cloud
- Spring Cloud Netflix Eureka
- Spring Cloud Gateway
- Redis / Memurai
- Resilience4j
- Maven
- REST APIs

## Key Features

- **Service Discovery:** Eureka Server enables services to register and discover one another.
- **API Gateway:** Centralized request routing using Spring Cloud Gateway.
- **Load Balancing:** Distributes requests across available service instances.
- **Rate Limiting:** Uses Redis-compatible storage to control incoming request traffic.
- **Circuit Breaker:** Uses Resilience4j to handle service failures gracefully.
- **Fallback Mechanism:** Provides a fallback response when the Product Service is unavailable.

## Project Structure

```text
smart-product-store/
│
├── eureka-server/
│
├── api-gateway/
│
├── product-service/
│
├── inventory-service/
│
└── README.md
```

## How to Run

1. Clone this repository:

   ```bash
   git clone https://github.com/charumathi0506/smart-product-store.git
   ```

2. Open the project in your preferred IDE.

3. Make sure Java, Maven, and Redis or Memurai are installed and configured.

4. Start the services in the following order:

   - Eureka Server
   - Product Service
   - Inventory Service
   - API Gateway

5. Access the application through the API Gateway.

   Default Gateway port: `8080`

   Check each service's `application.properties` file for its configured port and other settings.

## Learning Outcomes

Through this project, I gained practical experience with:

- Building microservices using Spring Boot.
- Implementing service discovery with Eureka.
- Configuring API Gateway routing.
- Understanding client-side load balancing.
- Implementing Redis-based rate limiting.
- Handling service failures using Circuit Breaker patterns.

## Author

**Charumathi**

GitHub: [@charumathi0506](https://github.com/charumathi0506)
