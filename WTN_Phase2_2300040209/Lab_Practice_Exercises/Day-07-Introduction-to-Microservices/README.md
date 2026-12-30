

\# Day 07 – Introduction to Microservices



\## 1. Objective

Develop a Monolithic Student Management application containing Student, Course, Marks, and Department modules. Understand Monolithic and Microservices architectures.



\## 2. Technologies Used

\- Java 21

\- Spring Boot 4

\- Spring Web

\- Spring Data JPA

\- H2 Database

\- Maven

\- Jakarta Validation



\## 3. Project Modules



1\. Student Module – Manage student details.

2\. Course Module – Manage courses and instructors.

3\. Marks Module – Manage student marks.

4\. Department Module – Manage department details.



\## 4. Dependencies



\- Spring Web – REST API development.

\- Spring Data JPA – Database operations.

\- H2 Database – In-memory database.

\- Validation – Input validation.

\- Spring Boot Maven Plugin – Application build and execution.



\## 5. Monolithic Architecture



All four modules are developed and deployed as a single Spring Boot application.



```mermaid

flowchart TD

&#x20;   A\[Client / REST API] --> B\[Spring Boot Monolithic Application]

&#x20;   B --> C\[Student Module]

&#x20;   B --> D\[Course Module]

&#x20;   B --> E\[Marks Module]

&#x20;   B --> F\[Department Module]

&#x20;   C --> G\[(H2 Database)]

&#x20;   D --> G

&#x20;   E --> G

&#x20;   F --> G

```



\## 6. API Endpoints



| Module | Endpoint | Operations |

|---|---|---|

| Student | /students | GET, POST, PUT, DELETE |

| Course | /courses | GET, POST, PUT, DELETE |

| Marks | /marks | GET, POST, PUT, DELETE |

| Department | /departments | GET, POST, PUT, DELETE |



\## 7. Monolithic vs Microservices



| Monolithic Architecture | Microservices Architecture |

|---|---|

| Single application | Multiple independent services |

| Single deployment unit | Independent deployment |

| Modules are tightly integrated | Services communicate through APIs |

| Entire application can be scaled | Individual services can be scaled |

| Simple initial development | Flexible for large applications |



\## 8. How to Run



1\. Open the project directory.

2\. Run `.\\mvnw.cmd spring-boot:run`.

3\. Application runs at `http://localhost:8091`.

4\. H2 Console: `http://localhost:8091/h2-console`.



\## 9. Testing Results



\- Student CRUD operations tested.

\- Course CRUD operations tested.

\- Marks CRUD operations tested.

\- Department CRUD operations tested.

\- REST API requests tested using PowerShell.

\- 16 screenshots included in the screenshots folder.



\## 10. Conclusion



Successfully developed a Monolithic Student Management application with four modules and understood the fundamental differences between Monolithic and Microservices architectures.



