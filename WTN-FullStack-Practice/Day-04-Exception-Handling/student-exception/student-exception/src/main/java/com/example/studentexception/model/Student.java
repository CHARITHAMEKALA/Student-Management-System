package com.example.studentexception.model;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class Student {

    private Integer studentId;

    @NotBlank(message = "Student name cannot be empty")
    private String studentName;

    @NotBlank(message = "Email cannot be empty")
    @Email(message = "Enter a valid email")
    private String email;

    @DecimalMin(value = "0.0", message = "Marks must be at least 0")
    @DecimalMax(value = "100.0", message = "Marks cannot exceed 100")
    private double marks;

    public Student() {
    }

    public Student(Integer studentId, String studentName, String email, double marks) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.email = email;
        this.marks = marks;
    }

    public Integer getStudentId() {
        return studentId;
    }

    public void setStudentId(Integer studentId) {
        this.studentId = studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public double getMarks() {
        return marks;
    }

    public void setMarks(double marks) {
        this.marks = marks;
    }
}