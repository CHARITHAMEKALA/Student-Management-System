# Day 13 - GenAI Generated REST API Test Cases

## Project: Student Management System

Base URL: http://localhost:8090

## 1. Authentication APIs

| Test ID | Method | Endpoint | Test Scenario | Expected Result |
|---|---|---|---|---|
| TC01 | POST | /auth/register | Register with valid user details | User registered successfully |
| TC02 | POST | /auth/register | Register with missing required fields | Validation error |
| TC03 | POST | /auth/register | Register with an already registered email | Duplicate registration rejected |
| TC04 | POST | /auth/login | Login with valid credentials | Authentication successful |
| TC05 | POST | /auth/login | Login with incorrect password | Authentication rejected |

## 2. Student APIs

| Test ID | Method | Endpoint | Test Scenario | Expected Result |
|---|---|---|---|---|
| TC06 | POST | /students | Create student with valid details | Student created |
| TC07 | GET | /students | Retrieve all students | Student list returned |
| TC08 | GET | /students/{id} | Retrieve existing student | Student details returned |
| TC09 | GET | /students/{id} | Retrieve non-existing student | Not found response |
| TC10 | GET | /students/email/{email} | Search student by email | Matching student returned |
| TC11 | PUT | /students/{id} | Update existing student | Student updated |
| TC12 | DELETE | /students/{id} | Delete existing student | Student deleted |

## 3. Course and Enrollment APIs

| Test ID | Method | Endpoint | Test Scenario | Expected Result |
|---|---|---|---|---|
| TC13 | POST | /courses | Create course with valid details | Course created |
| TC14 | GET | /courses | Retrieve all courses | Course list returned |
| TC15 | GET | /courses/{id} | Retrieve existing course | Course details returned |
| TC16 | PUT | /courses/{id} | Update existing course | Course updated |
| TC17 | DELETE | /courses/{id} | Delete existing course | Course deleted |
| TC18 | POST | /courses/enrollments/{courseId} | Enroll authenticated student | Enrollment created |
| TC19 | GET | /courses/enrollments/my | Retrieve own enrollments | Enrollment list returned |

## 4. Faculty APIs

| Test ID | Method | Endpoint | Test Scenario | Expected Result |
|---|---|---|---|---|
| TC20 | POST | /faculties | Create faculty | Faculty created |
| TC21 | GET | /faculties | Retrieve all faculty | Faculty list returned |
| TC22 | GET | /faculties/{id} | Retrieve existing faculty | Faculty details returned |
| TC23 | PUT | /faculties/{id} | Update faculty | Faculty updated |
| TC24 | DELETE | /faculties/{id} | Delete faculty | Faculty deleted |

## 5. Attendance APIs

| Test ID | Method | Endpoint | Test Scenario | Expected Result |
|---|---|---|---|---|
| TC25 | POST | /attendance | Create attendance record | Attendance created |
| TC26 | GET | /attendance | Retrieve attendance records | Attendance list returned |
| TC27 | GET | /attendance/{id} | Retrieve attendance by ID | Attendance details returned |
| TC28 | GET | /attendance/percentage/{studentId} | Get student attendance percentage | Percentage returned |
| TC29 | PUT | /attendance/{id} | Update attendance record | Attendance updated |
| TC30 | DELETE | /attendance/{id} | Delete attendance record | Attendance deleted |

## 6. Results APIs

| Test ID | Method | Endpoint | Test Scenario | Expected Result |
|---|---|---|---|---|
| TC31 | POST | /results | Create student result | Result created |
| TC32 | GET | /results | Retrieve all results | Results list returned |
| TC33 | GET | /results/{id} | Retrieve result by ID | Result details returned |
| TC34 | GET | /results/student/{studentId} | Retrieve results for a student | Student results returned |
| TC35 | GET | /results/report/{studentId} | Generate student result report | Report returned |
| TC36 | PUT | /results/{id} | Update result | Result updated |
| TC37 | DELETE | /results/{id} | Delete result | Result deleted |

## 7. General API Testing Checks

- Verify HTTP status codes.
- Verify response JSON structure.
- Verify required-field validation.
- Verify invalid IDs and missing records.
- Verify authentication and authorization.
- Verify database changes after create, update and delete.
- Verify error messages for invalid requests.

## Conclusion

GenAI was used to generate REST API test scenarios for the Student Management System. The generated test cases cover authentication, students, courses, enrollment, faculty, attendance and results APIs.

Note: Expected responses are test expectations. Confirm actual status codes and validation behavior against the running application.
