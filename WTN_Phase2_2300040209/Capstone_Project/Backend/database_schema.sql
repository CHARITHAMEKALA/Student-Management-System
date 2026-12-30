CREATE DATABASE IF NOT EXISTS student_management;
CREATE DATABASE IF NOT EXISTS faculty_management;
CREATE DATABASE IF NOT EXISTS course_management;
CREATE DATABASE IF NOT EXISTS attendance_management;
CREATE DATABASE IF NOT EXISTS result_management;
CREATE DATABASE IF NOT EXISTS auth_management;

USE student_management;
CREATE TABLE IF NOT EXISTS students (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(255) NOT NULL,
    phone VARCHAR(255),
    department VARCHAR(255),
    year VARCHAR(255)
);

USE faculty_management;
CREATE TABLE IF NOT EXISTS faculties (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(255) NOT NULL,
    phone VARCHAR(255),
    department VARCHAR(255),
    designation VARCHAR(255),
    subject VARCHAR(255)
);

USE course_management;
CREATE TABLE IF NOT EXISTS courses (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    course_code VARCHAR(30) NOT NULL,
    course_name VARCHAR(100) NOT NULL,
    description VARCHAR(255),
    department VARCHAR(255) NOT NULL,
    credits INT NOT NULL,
    faculty_name VARCHAR(255)
);

CREATE TABLE IF NOT EXISTS enrollments (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    student_id BIGINT NOT NULL,
    student_email VARCHAR(255) NOT NULL,
    course_id BIGINT NOT NULL,
    course_code VARCHAR(255),
    course_name VARCHAR(255),
    status VARCHAR(255),
    enrollment_date DATETIME,
    CONSTRAINT uk_student_course UNIQUE (student_id, course_id)
);

USE attendance_management;
CREATE TABLE IF NOT EXISTS attendance (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    student_id BIGINT NOT NULL,
    student_name VARCHAR(255) NOT NULL,
    course_code VARCHAR(255) NOT NULL,
    attendance_date DATE NOT NULL,
    status VARCHAR(255) NOT NULL
);

USE result_management;
CREATE TABLE IF NOT EXISTS results (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    student_id BIGINT NOT NULL,
    student_name VARCHAR(255) NOT NULL,
    course_code VARCHAR(255) NOT NULL,
    exam_name VARCHAR(255) NOT NULL,
    total_marks INT NOT NULL,
    obtained_marks INT NOT NULL,
    grade VARCHAR(255),
    result_date DATE NOT NULL
);

USE auth_management;
CREATE TABLE IF NOT EXISTS users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(255) UNIQUE,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(255) NOT NULL
);
