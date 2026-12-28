\# Day 02 – Spring Data JPA and Database Connectivity



\## Objective

To develop a Spring Boot Student Management application using Spring Data JPA and MySQL.



\## Technologies Used

\- Java 17

\- Spring Boot

\- Spring Data JPA

\- MySQL

\- Maven

\- REST API



\## Student Entity

\- Student ID

\- Student Name

\- Department

\- Email

\- Marks



\## Database Configuration

\- Database Name: studentdb

\- Table Name: students

\- ORM: Hibernate



\## Repository

Created StudentRepository extending JpaRepository.



Custom methods:

\- findByDepartment()

\- findByStudentName()

\- findByMarksGreaterThan()



\## REST API Endpoints

\- POST /students – Add student

\- GET /students – Get all students

\- GET /students/{id} – Get student by ID

\- PUT /students/{id} – Update student

\- DELETE /students/{id} – Delete student

\- GET /students/department/{department}

\- GET /students/name/{name}

\- GET /students/marks/{marks}



\## Testing Results

\- Successfully added student records.

\- Retrieved all students and individual student details.

\- Updated student information.

\- Deleted student records.

\- Tested custom repository queries.

\- Verified student records directly in MySQL.



\## Conclusion

Successfully implemented Student Management using Spring Data JPA and MySQL with CRUD operations and custom query methods.

