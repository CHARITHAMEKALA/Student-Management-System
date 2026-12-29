package com.wtn.marks.kafka;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class StudentEventConsumer {

    @KafkaListener(
        topics = "student-events",
        groupId = "marks-service-group"
    )
    public void consumeStudentEvent(String event) {
        System.out.println("Student registration event received by Marks Service:");
        System.out.println(event);
    }
}
