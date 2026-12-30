# Netflix OSS and Spring Cloud – Eureka Service Discovery

## Objective
Implement service discovery using Netflix Eureka and Spring Cloud.

## Technologies
- Java 21
- Spring Boot 3.5.3
- Spring Cloud 2025.0.0
- Netflix Eureka Server
- Eureka Client
- Maven

## Services

| Service | Port | Purpose |
|---|---:|---|
| Eureka Server | 8761 | Service Registry |
| Client Service | 8091 | Eureka Client |

## Features
- Eureka Server configuration
- Service registration and discovery
- Eureka Client configuration
- REST API using Spring Boot

## Dashboard
http://localhost:8761

## REST API
GET http://localhost:8091/hello

## Expected Response
Hello from Eureka Client Service!

## Learning Outcome
Learned how microservices register with and discover services through Netflix Eureka.
