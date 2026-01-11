# Student Fee Microservices Assessment

This repository contains two Spring Boot microservices built as part of the Microservices Assessment.

## Microservices
1. Student Service
2. Fee / Receipt Service

## Tech Stack
- Java 17
- Spring Boot 3.2.x
- Spring Data JPA
- H2 In-Memory Database
- OpenFeign
- OpenAPI (Swagger)
- Maven

---

## Swagger

http://localhost:8082/swagger-ui.html

## H2 Console

    http://localhost:8082/h2-console

JDBC URL: jdbc:h2:mem:studentdb

## 1. Student Service

### Port
8082

### Start Service
```bash
cd student-service
mvn spring-boot:run
