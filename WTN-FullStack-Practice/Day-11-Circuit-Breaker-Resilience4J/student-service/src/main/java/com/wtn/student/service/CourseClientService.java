package com.wtn.student.service;

import io.github.resilience4j.circuitbreaker.CircuitBreaker;
import io.github.resilience4j.circuitbreaker.CircuitBreakerConfig;
import org.springframework.stereotype.Service;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

@Service
public class CourseClientService {

    private final HttpClient httpClient = HttpClient.newHttpClient();

    private final CircuitBreaker circuitBreaker = CircuitBreaker.of(
        "courseService",
        CircuitBreakerConfig.custom()
            .failureRateThreshold(50)
            .slidingWindowSize(4)
            .minimumNumberOfCalls(4)
            .waitDurationInOpenState(Duration.ofSeconds(10))
            .permittedNumberOfCallsInHalfOpenState(2)
            .build()
    );

    public String getCourses() {
        try {
            return circuitBreaker.executeSupplier(() -> {
                try {
                    HttpRequest request = HttpRequest.newBuilder()
                        .uri(URI.create("http://localhost:8088/courses"))
                        .GET()
                        .build();

                    return httpClient.send(request,
                        HttpResponse.BodyHandlers.ofString()).body();
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            });
        } catch (Exception e) {
            return "Fallback: Course Service is unavailable. Please try later.";
        }
    }

    public String getCircuitBreakerState() {
        return circuitBreaker.getState().toString();
    }
}
