# Day 10 - Spring Cloud Gateway

## Objective
Implement an API Gateway using Spring Cloud Gateway and Eureka Service Discovery.

## Technologies
- Java 21
- Spring Boot 4.2.1
- Spring Cloud 2026.0.1
- Spring Cloud Gateway
- Netflix Eureka
- Maven

## Gateway Configuration
- Gateway Port: 8090
- Eureka Server: 8761

## Routes

| Gateway Endpoint | Target Service |
|---|---|
| /api/students/** | student-service |
| /api/courses/** | course-service |
| /api/marks/** | marks-service |

## Service Ports
- Student Service: 8081
- Course Service: 8088
- Marks Service: 8089

## Testing
Successfully tested GET endpoints through API Gateway:
- GET /api/students
- GET /api/courses
- GET /api/marks

All services registered successfully with Eureka.

## Result
Spring Cloud Gateway was configured successfully and all three microservices were accessible through the API Gateway.
