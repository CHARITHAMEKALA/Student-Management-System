\# Day 04 – Exception Handling and REST API Validation



\## Project Name

Student Exception Handling



\## Technologies Used

\- Java 17

\- Spring Boot 4

\- Spring Web

\- Spring Validation

\- Maven

\- PowerShell



\## Features

1\. Create a student using POST API.

2\. Retrieve all students using GET API.

3\. Retrieve student by ID.

4\. Handle student not found exception.

5\. Handle duplicate student email exception.

6\. Validate student name.

7\. Validate email format.

8\. Validate marks between 0 and 100.

9\. Handle exceptions globally using `@RestControllerAdvice`.



\## API Endpoints



| Method | Endpoint | Description |

|---|---|---|

| POST | /students | Add student |

| GET | /students | Get all students |

| GET | /students/{id} | Get student by ID |



\## Exception Handling

\- 400 – Bad Request

\- 404 – Student Not Found

\- 409 – Duplicate Student Email



\## Validation

\- Student name cannot be empty.

\- Email must be valid.

\- Marks must be between 0 and 100.



\## Testing

All POST and GET APIs, custom exceptions, and validation scenarios were tested successfully using PowerShell.



\## Status

Completed successfully.

