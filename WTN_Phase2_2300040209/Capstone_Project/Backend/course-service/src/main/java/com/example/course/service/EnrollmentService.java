
package com.example.course.service;

import com.example.course.entity.Course;
import com.example.course.entity.Enrollment;
import com.example.course.kafka.KafkaProducer;
import com.example.course.repository.CourseRepository;
import com.example.course.repository.EnrollmentRepository;
import com.example.course.security.JwtUtil;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.client.HttpClientErrorException;

import java.util.List;
import java.util.Map;

@Service
public class EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;
    private final CourseRepository courseRepository;
    private final JwtUtil jwtUtil;
    private final KafkaProducer kafkaProducer;

    private final RestTemplate restTemplate = new RestTemplate();

    public EnrollmentService(
            EnrollmentRepository enrollmentRepository,
            CourseRepository courseRepository,
            JwtUtil jwtUtil,
            KafkaProducer kafkaProducer) {

        this.enrollmentRepository = enrollmentRepository;
        this.courseRepository = courseRepository;
        this.jwtUtil = jwtUtil;
        this.kafkaProducer = kafkaProducer;
    }

    public Enrollment enrollStudent(String token, Long courseId) {

        String email = jwtUtil.extractEmail(token);
        String role = jwtUtil.extractRole(token);

        if (!"STUDENT".equals(role)) {
            throw new IllegalArgumentException(
                "Only students can enroll in courses"
            );
        }

        Map student;

        try {
            student = restTemplate.getForObject(
                "http://localhost:8081/students/email/" + email,
                Map.class
            );

        } catch (HttpClientErrorException e) {
            throw new IllegalArgumentException(
                "Student profile not found. Please contact admin."
            );
        }

        if (student == null || student.get("id") == null) {
            throw new IllegalArgumentException(
                "Student profile not found. Please contact admin."
            );
        }

        Long studentId = Long.valueOf(
            student.get("id").toString()
        );

        Course course = courseRepository.findById(courseId)
            .orElseThrow(() ->
                new IllegalArgumentException("Course not found")
            );

        if (enrollmentRepository.existsByStudentIdAndCourseId(
                studentId, courseId)) {

            throw new IllegalArgumentException(
                "You are already enrolled in this course"
            );
        }

        Enrollment enrollment = new Enrollment();

        enrollment.setStudentId(studentId);
        enrollment.setStudentEmail(email);
        enrollment.setCourseId(course.getId());
        enrollment.setCourseCode(course.getCourseCode());
        enrollment.setCourseName(course.getCourseName());
        enrollment.setStatus("ENROLLED");

        Enrollment savedEnrollment =
            enrollmentRepository.save(enrollment);

        String message = "Student " + email
            + " successfully enrolled in course "
            + course.getCourseName()
            + " (" + course.getCourseCode() + ")";

        kafkaProducer.sendMessage(message);

        return savedEnrollment;
    }

    public List<Enrollment> getMyEnrollments(String token) {

        String email = jwtUtil.extractEmail(token);

        return enrollmentRepository.findByStudentEmail(email);
    }

    public List<Enrollment> getAllEnrollments() {

        return enrollmentRepository
            .findAllByOrderByEnrollmentDateDesc();
    }
}
