package com.example.course.controller;

import com.example.course.entity.Enrollment;
import com.example.course.service.EnrollmentService;
import org.springframework.http.HttpHeaders;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/courses/enrollments")
public class EnrollmentController {

    private final EnrollmentService enrollmentService;

    public EnrollmentController(EnrollmentService enrollmentService) {
        this.enrollmentService = enrollmentService;
    }

    private String getToken(String authHeader) {
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            throw new RuntimeException("Authorization token missing");
        }
        return authHeader.substring(7);
    }

    @PostMapping("/{courseId}")
    public Enrollment enrollStudent(
            @RequestHeader(HttpHeaders.AUTHORIZATION) String authHeader,
            @PathVariable Long courseId) {

        String token = getToken(authHeader);
        return enrollmentService.enrollStudent(token, courseId);
    }

    @GetMapping("/my")
    public List<Enrollment> getMyEnrollments(
            @RequestHeader(HttpHeaders.AUTHORIZATION) String authHeader) {

        String token = getToken(authHeader);
        return enrollmentService.getMyEnrollments(token);
    }

    @GetMapping
    public List<Enrollment> getAllEnrollments() {
        return enrollmentService.getAllEnrollments();
    }
}