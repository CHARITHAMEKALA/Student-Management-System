
package com.example.auth.service;

import com.example.auth.entity.User;
import com.example.auth.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

@Service
public class AuthService {

    private static final Logger logger =
            LoggerFactory.getLogger(AuthService.class);

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final RestTemplate restTemplate;

    public AuthService(UserRepository userRepository,
                       PasswordEncoder passwordEncoder,
                       JwtService jwtService,
                       RestTemplate restTemplate) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
        this.restTemplate = restTemplate;
    }

    public User register(User user) {

        logger.info("User registration started for email: {}", user.getEmail());

        if (userRepository.existsByEmail(user.getEmail())) {
            logger.warn("Registration failed: email already registered");
            throw new IllegalArgumentException("Email already registered");
        }

        if (user.getRole() == null || user.getRole().isBlank()) {
            user.setRole("STUDENT");
        }

        user.setPassword(passwordEncoder.encode(user.getPassword()));

        User savedUser = userRepository.save(user);

        // Automatically create student profile for STUDENT role
        if ("STUDENT".equalsIgnoreCase(savedUser.getRole())) {

            try {
                Map<String, String> student = new HashMap<>();
                student.put("name", savedUser.getName());
                student.put("email", savedUser.getEmail());

                HttpHeaders headers = new HttpHeaders();
                headers.setContentType(MediaType.APPLICATION_JSON);

                HttpEntity<Map<String, String>> request =
                        new HttpEntity<>(student, headers);

                restTemplate.postForObject(
                        "http://student-service/students",
                        request,
                        Map.class
                );

                logger.info("Student profile created for: {}",
                        savedUser.getEmail());

            } catch (Exception e) {
                userRepository.delete(savedUser);

                logger.error("Student profile creation failed for: {}",
                        savedUser.getEmail(), e);

                throw new RuntimeException(
                        "Student profile creation failed. Registration cancelled."
                );
            }
        }

        logger.info("User registered successfully with ID: {}", savedUser.getId());

        return savedUser;
    }

    public Map<String, String> login(String email, String password) {

        logger.info("Login attempt for email: {}", email);

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> {
                    logger.warn("Login failed: user not found");
                    return new IllegalArgumentException("User not found");
                });

        if (!passwordEncoder.matches(password, user.getPassword())) {
            logger.warn("Login failed: invalid password");
            throw new IllegalArgumentException("Invalid password");
        }

        String token = jwtService.generateToken(
                user.getEmail(),
                user.getRole()
        );

        Map<String, String> response = new HashMap<>();
        response.put("token", token);
        response.put("name", user.getName());
        response.put("email", user.getEmail());
        response.put("role", user.getRole());
        response.put("message", "Login successful");

        logger.info("Login successful for email: {}", email);

        return response;
    }
}
