# Day 13 – GenAI Exercise 3
## Generate and Verify Sample SQL Queries

### 1. Database Details
- Database: student_management
- Table: students
- Primary Key: id (Auto Increment)

### 2. Create Table

    CREATE TABLE students (
        id BIGINT AUTO_INCREMENT PRIMARY KEY,
        name VARCHAR(100) NOT NULL,
        email VARCHAR(255) NOT NULL,
        phone VARCHAR(255),
        department VARCHAR(255),
        year VARCHAR(255)
    );

### 3. Insert Records

    INSERT INTO students (name, email, phone, department, year)
    VALUES ('Charitha', 'charitha@example.com', '9876543210', 'ECE', '4');

### 4. Retrieve All Students

    SELECT * FROM students;

### 5. Retrieve by ID

    SELECT * FROM students WHERE id = 1;

### 6. Search by Department

    SELECT * FROM students WHERE department = 'ECE';

### 7. Search by Email

    SELECT * FROM students WHERE email = 'charitha@example.com';

### 8. Update Student

    UPDATE students SET department = 'CSE' WHERE id = 1;

### 9. Delete Student

    DELETE FROM students WHERE id = 3;

### 10. Count Students by Department

    SELECT department, COUNT(*) AS total_students
    FROM students GROUP BY department;

### 11. Verification
These are sample MySQL queries based on the Student entity. They must be executed against the actual database to confirm their results.

### 12. Conclusion
GenAI generated SQL queries for creating, inserting, retrieving, updating, deleting and grouping student records.
