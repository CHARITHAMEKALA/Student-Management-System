package com.example.studentexception.controller;

import com.example.studentexception.model.Student;
import com.example.studentexception.exception.StudentNotFoundException;
import com.example.studentexception.exception.DuplicateStudentException;
import com.example.studentexception.exception.InvalidMarksException;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final List<Student> students = new ArrayList<>();
    private int nextId = 1;

    @PostMapping
    public ResponseEntity<Student> addStudent(@Valid @RequestBody Student student) {

        if (student.getMarks() < 0 || student.getMarks() > 100) {
            throw new InvalidMarksException("Marks must be between 0 and 100");
        }

        boolean duplicate = students.stream()
                .anyMatch(s -> s.getEmail().equalsIgnoreCase(student.getEmail()));

        if (duplicate) {
            throw new DuplicateStudentException("Student email already exists");
        }

        student.setStudentId(nextId++);
        students.add(student);

        return new ResponseEntity<>(student, HttpStatus.CREATED);
    }

    @GetMapping
    public List<Student> getAllStudents() {
        return students;
    }

    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable int id) {

        return students.stream()
                .filter(s -> s.getStudentId() == id)
                .findFirst()
                .orElseThrow(() ->
                        new StudentNotFoundException("Student not found with ID: " + id));
    }
}