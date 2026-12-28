

\# Day 5 - Spring Testing and Mocking



\## Project Overview

This project demonstrates unit testing and integration testing in Spring Boot using JUnit 5, Mockito, and MockMvc.



\## Technologies Used

\- Java 17

\- Spring Boot 4.0.11

\- Spring Web MVC

\- JUnit 5

\- Mockito

\- MockMvc

\- Maven



\## Project Structure



```text

student-testing/

├── src/

│   ├── main/

│   │   └── java/com/example/studenttesting/

│   │       ├── model/

│   │       │   └── Student.java

│   │       ├── repository/

│   │       │   ├── StudentRepository.java

│   │       │   └── InMemoryStudentRepository.java

│   │       ├── service/

│   │       │   └── StudentService.java

│   │       └── controller/

│   │           └── StudentController.java

│   └── test/

│       └── java/com/example/studenttesting/

│           ├── service/

│           │   └── StudentServiceTest.java

│           └── controller/

│               └── StudentControllerTest.java

└── pom.xml

```



\## Exercises Completed



\### Exercise 1: JUnit Test Cases

Created JUnit test cases for StudentService.



\### Exercise 2: Student Operations Testing

\- Student creation

\- Student retrieval

\- Student not found

\- Student deletion

\- Get all students



\### Exercise 3: Mockito Testing

Implemented:

\- `@Mock`

\- `@InjectMocks`

\- `when()`

\- `thenReturn()`

\- `verify()`



\### Exercise 4: REST API Testing

Used MockMvc to test REST endpoints:

\- POST `/students`

\- GET `/students`

\- GET `/students/{id}`

\- DELETE `/students/{id}`



\## How to Run the Project



Run the application:



```bash

mvn spring-boot:run

```



\## How to Execute Tests



```bash

mvn test

```



Or using Maven Wrapper:



```powershell

.\\mvnw.cmd clean test

```



\## Conclusion



Successfully implemented unit testing and REST API integration testing using JUnit 5, Mockito, and MockMvc in Spring Boot.



