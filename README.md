# Show Service (Spring Boot)

## Overview
This project implements a backend service to fetch movie shows with pagination, sorting, validation, and clean architecture.

---

## Features
- View shows by city
- Pagination support
- Sorting (price, startTime, movie)
- DTO-based API design
- Request validation (`@Valid`)
- Global exception handling
- Swagger API documentation
- H2 in-memory database

---

## Architecture

Controller → Service → Repository → Database

- Controller: Handles API requests
- Service: Business logic
- Repository: Database interaction
- Database: Stores show data

---

## How to Run

### Prerequisites
- Java 17+
- Maven

### Run
mvn spring-boot:run

OR run `ShowServiceApplication` from IDE

---

## 🌐 Access

Swagger UI:
http://localhost:8181/swagger-ui.html

H2 Console:
http://localhost:8181/h2-console

JDBC URL: jdbc:h2:mem:testdb  
Username: sa  
Password: (empty)

---

## API

POST /shows/search

### Sample Request
{
"city": "Pune",
"page": 0,
"size": 5,
"sortBy": "price"
}

---

## Sample Data

INSERT INTO SHOW (movie, city, start_time, price) VALUES

('Avengers', 'Pune', '2026-04-20T10:00:00', 200),

('Avengers', 'Pune', '2026-04-20T13:00:00', 220),

('Avengers', 'Pune', '2026-04-20T16:00:00', 250),

('Batman', 'Pune', '2026-04-20T11:00:00', 180),

('Batman', 'Pune', '2026-04-20T14:00:00', 200),

('Inception', 'Pune', '2026-04-20T12:00:00', 220),

('Interstellar', 'Pune', '2026-04-20T16:30:00', 280),

('Joker', 'Pune', '2026-04-20T17:30:00', 260),

('Avatar', 'Mumbai', '2026-04-20T18:00:00', 400);

---

## Design Decisions

- DTOs used to decouple API from database
- Pagination using Spring Pageable for scalability
- Sorting handled at DB level for efficiency
- Validation using @Valid for clean input handling
- Global exception handler for consistent error responses

---

## Microservice-Ready Design

### 1. Service Decomposition
- Show Service → manages shows
- Movie Service → manages movie metadata (future)
- Theatre Service → manages theatre/location (future)
- Booking Service → handles ticket booking (future)

---

### 2. Communication
- REST APIs for synchronous communication
- Event-driven (Kafka) for asynchronous updates

---

### 3. Database Strategy
- Each service owns its own database
- No shared database across services

---

### 4. API Gateway
Client → API Gateway → Services

---

## Conclusion

This project demonstrates:
- Clean backend design
- Scalable architecture
- Readiness for microservices transition
