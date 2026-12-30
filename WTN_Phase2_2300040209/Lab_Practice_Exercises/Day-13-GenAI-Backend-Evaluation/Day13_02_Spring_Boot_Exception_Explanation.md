# Day 13 – GenAI Exercise 2
## Spring Boot Exception Explanation and Debugging

### 1. Existing Exception Handling

Student Service and Auth Service use @RestControllerAdvice with GlobalExceptionHandler.

### 2. Exceptions Identified

| Exception | Purpose | HTTP Status |
|---|---|---|
| MethodArgumentNotValidException | Request validation errors | 400 |
| IllegalArgumentException | Invalid input, duplicate email, invalid password | 400 |
| ResponseStatusException | HTTP status errors such as 404 | Varies |
| RuntimeException | Unexpected runtime failures | 500 |
| Exception | General unexpected errors | 500 |

### 3. Example Issue

During student registration, Auth Service saves the user and calls Student Service to create a student profile.

If Student Service is unavailable or the request fails, Auth Service deletes the saved user and throws RuntimeException.

### 4. GenAI Suggested Debugging Steps

1. Check Auth Service and Student Service logs.
2. Verify both services are running.
3. Check Eureka service registration.
4. Verify the Student Service endpoint.
5. Check database connectivity.
6. Verify request data and validation rules.
7. Test the registration API using Postman.

### 5. Possible Improvements

- Use consistent error response structures across services.
- Add more meaningful error codes.
- Avoid exposing sensitive internal exception details.
- Add logging with correlation IDs.
- Add automated tests for exception handlers.

### 6. Conclusion

GenAI helped identify the existing exception-handling mechanisms, explain their purpose, and suggest practical debugging and improvement steps.
