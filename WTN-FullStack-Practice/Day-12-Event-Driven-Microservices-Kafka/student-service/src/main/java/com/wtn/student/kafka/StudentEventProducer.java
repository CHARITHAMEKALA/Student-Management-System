package com.wtn.student.kafka;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.wtn.student.Student;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;
import java.util.Map;

@Component
public class StudentEventProducer {

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final ObjectMapper objectMapper;

    public StudentEventProducer(
            KafkaTemplate<String, String> kafkaTemplate,
            ObjectMapper objectMapper) {
        this.kafkaTemplate = kafkaTemplate;
        this.objectMapper = objectMapper;
    }

    public void sendStudentRegistered(Student student) {
        try {
            String event = objectMapper.writeValueAsString(Map.of(
                "event", "STUDENT_REGISTERED",
                "studentId", student.getStudentId(),
                "studentName", student.getStudentName(),
                "email", student.getEmail(),
                "department", student.getDepartment()
            ));

            kafkaTemplate.send("student-events", event);
            System.out.println("Student event sent: " + event);
        } catch (Exception e) {
            throw new RuntimeException("Failed to send student event", e);
        }
    }
}

