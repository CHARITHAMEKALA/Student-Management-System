# Day 6 – API Documentation using OpenAPI and Swagger

## WTN Full Stack Practice

### Objective
Document and test Student CRUD REST APIs using OpenAPI and Swagger UI.

## Technologies Used
- Java 21
- Spring Boot 4.0.0
- Spring Data JPA
- H2 Database
- Springdoc OpenAPI 3.0.0
- Swagger UI
- Maven

## Features
- Create a student
- Retrieve all students
- Retrieve student by ID
- Update student details
- Delete a student
- Validate student name, email, and marks
- Interactive API documentation using Swagger UI

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | /students | Create student |
| GET | /students | Get all students |
| GET | /students/{id} | Get student by ID |
| PUT | /students/{id} | Update student |
| DELETE | /students/{id} | Delete student |

## Swagger UI
http://localhost:8086/swagger-ui/index.html

## API Documentation
http://localhost:8086/v3/api-docs

## Database
H2 in-memory database: studentdb

## Screenshots
Screenshots of POST, GET, PUT, and DELETE operations are available in the screenshots folder.

## How to Run
1. Open the student-swagger project folder.
2. Run `.\mvnw.cmd spring-boot:run`.
3. Open the Swagger UI URL in your browser.
4. Test the Student CRUD APIs.

## Test Results
- POST – 201 Created
- GET – 200 OK
- PUT – Update successful
- DELETE – 204 No Content
- GET after DELETE – Student deletion verified

## Conclusion
Successfully implemented and tested Student CRUD REST APIs with interactive OpenAPI documentation using Swagger UI.
