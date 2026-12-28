package com.example.auth.service;

import com.example.auth.entity.User;
import com.example.auth.repository.UserRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AuthServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private JwtService jwtService;

    @InjectMocks
    private AuthService authService;

    private User user;

    @BeforeEach
    void setUp() {
        user = new User();
        user.setName("Charitha");
        user.setEmail("charitha@gmail.com");
        user.setPassword("password123");
        user.setRole("STUDENT");
    }

    @Test
    void testRegisterSuccess() {

        when(userRepository.existsByEmail(user.getEmail()))
                .thenReturn(false);

        when(passwordEncoder.encode("password123"))
                .thenReturn("encodedPassword");

        when(userRepository.save(any(User.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        User result = authService.register(user);

        assertNotNull(result);
        assertEquals("encodedPassword", result.getPassword());
        assertEquals("STUDENT", result.getRole());

        verify(userRepository).save(user);
    }

    @Test
    void testRegisterDuplicateEmail() {

        when(userRepository.existsByEmail(user.getEmail()))
                .thenReturn(true);

        IllegalArgumentException exception =
                assertThrows(IllegalArgumentException.class,
                        () -> authService.register(user));

        assertEquals("Email already registered", exception.getMessage());

        verify(userRepository, never()).save(any(User.class));
    }

    @Test
    void testRegisterDefaultRole() {

        user.setRole(null);

        when(userRepository.existsByEmail(user.getEmail()))
                .thenReturn(false);

        when(passwordEncoder.encode("password123"))
                .thenReturn("encodedPassword");

        when(userRepository.save(any(User.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        User result = authService.register(user);

        assertEquals("STUDENT", result.getRole());
    }

    @Test
    void testLoginSuccess() {

        when(userRepository.findByEmail("charitha@gmail.com"))
                .thenReturn(Optional.of(user));

        when(passwordEncoder.matches("password123", "password123"))
                .thenReturn(true);

        when(jwtService.generateToken("charitha@gmail.com", "STUDENT"))
                .thenReturn("sample-jwt-token");

        Map<String, String> response =
                authService.login("charitha@gmail.com", "password123");

        assertEquals("sample-jwt-token", response.get("token"));
        assertEquals("Charitha", response.get("name"));
        assertEquals("charitha@gmail.com", response.get("email"));
        assertEquals("STUDENT", response.get("role"));
        assertEquals("Login successful", response.get("message"));
    }

    @Test
    void testLoginInvalidPassword() {

        when(userRepository.findByEmail("charitha@gmail.com"))
                .thenReturn(Optional.of(user));

        when(passwordEncoder.matches("wrongpassword", "password123"))
                .thenReturn(false);

        IllegalArgumentException exception =
                assertThrows(IllegalArgumentException.class,
                        () -> authService.login(
                                "charitha@gmail.com",
                                "wrongpassword"));

        assertEquals("Invalid password", exception.getMessage());

        verify(jwtService, never()).generateToken(anyString(), anyString());
    }

    @Test
    void testLoginUserNotFound() {

        when(userRepository.findByEmail("unknown@gmail.com"))
                .thenReturn(Optional.empty());

        IllegalArgumentException exception =
                assertThrows(IllegalArgumentException.class,
                        () -> authService.login(
                                "unknown@gmail.com",
                                "password123"));

        assertEquals("User not found", exception.getMessage());
    }
}