package com.example.gateway.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

import java.util.Map;

@RestController
public class FallbackController {

    @RequestMapping("/fallback/student")
    public Mono<ResponseEntity<Map<String, String>>> studentFallback() {
        return fallback("Student Service is temporarily unavailable.");
    }

    @RequestMapping("/fallback/faculty")
    public Mono<ResponseEntity<Map<String, String>>> facultyFallback() {
        return fallback("Faculty Service is temporarily unavailable.");
    }

    @RequestMapping("/fallback/course")
    public Mono<ResponseEntity<Map<String, String>>> courseFallback() {
        return fallback("Course Service is temporarily unavailable.");
    }

    @RequestMapping("/fallback/attendance")
    public Mono<ResponseEntity<Map<String, String>>> attendanceFallback() {
        return fallback("Attendance Service is temporarily unavailable.");
    }

    @RequestMapping("/fallback/result")
    public Mono<ResponseEntity<Map<String, String>>> resultFallback() {
        return fallback("Result Service is temporarily unavailable.");
    }

    private Mono<ResponseEntity<Map<String, String>>> fallback(String message) {
        return Mono.just(
            ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE)
                .body(Map.of(
                    "status", "SERVICE_UNAVAILABLE",
                    "message", message
                ))
        );
    }
}
