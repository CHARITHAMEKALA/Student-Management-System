# Convert Monolith into Microservices

## Objective
Convert a monolithic application into three independent Spring Boot microservices.

## Technologies
- Java 21
- Spring Boot
- Spring Data JPA
- REST APIs
- H2 Database
- Maven

## Microservices

| Service | Port | Database |
|---|---|---|
| Student Service | 8081 | studentdb |
| Course Service | 8088 | coursedb |
| Marks Service | 8089 | marksdb |

## Features
- Independent Spring Boot applications
- Separate H2 databases
- Entity, Repository, Service and Controller layers
- CRUD REST APIs

## API Endpoints
- Student: http://localhost:8081/students
- Course: http://localhost:8088/courses
- Marks: http://localhost:8089/marks

## Learning Outcome
Learned to convert a monolithic application into independent microservices.

