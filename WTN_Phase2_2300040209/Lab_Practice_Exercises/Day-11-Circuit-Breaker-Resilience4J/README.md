# Day 11 - Circuit Breaker using Resilience4J

## Objective
Implement Circuit Breaker pattern in Student Service using Resilience4J.

## Tasks Completed
1. Integrated Resilience4J into Student Service.
2. Configured failure threshold, sliding window, wait duration and fallback response.
3. Simulated Course Service failure by stopping the service.
4. Verified fallback response through `/students/courses`.
5. Observed Circuit Breaker states:
   - CLOSED
   - OPEN
   - HALF_OPEN

## Configuration
- Failure Rate Threshold: 50%
- Sliding Window Size: 4 calls
- Minimum Number of Calls: 4
- Wait Duration in OPEN State: 10 seconds
- Permitted Calls in HALF_OPEN State: 2

## Endpoints
- `GET /students/courses`
- `GET /students/circuit-breaker-state`

## Technologies
Java 21, Spring Boot, Resilience4J, Maven, H2 Database, Eureka.

## Screenshots
See the `screenshots` folder for dependency resolution, build, registration, fallback and Circuit Breaker state verification.
