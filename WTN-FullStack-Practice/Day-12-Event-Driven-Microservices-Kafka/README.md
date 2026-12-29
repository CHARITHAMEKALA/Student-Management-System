# Day 12 - Event-Driven Microservices using Apache Kafka

## Objective
Implement event-driven communication between Student Service and Marks Service using Apache Kafka.

## Workflow
Student Registration → Kafka Producer → student-events topic → Kafka Consumer → Marks Service

## Tasks Completed
1. Started Apache Kafka broker using Docker.
2. Created Kafka topic: student-events.
3. Configured Kafka Producer in Student Service.
4. Published STUDENT_REGISTERED event after student registration.
5. Configured Kafka Consumer in Marks Service.
6. Received and displayed student registration event.
7. Verified event message in Kafka topic.

## Services
- Student Service: http://localhost:8081
- Marks Service: http://localhost:8089
- Kafka Broker: localhost:9092
- Kafka Topic: student-events

## Test
POST http://localhost:8081/students

Request:
{
  "studentName": "Student One",
  "email": "student1@example.com",
  "department": "ECE"
}

The event was successfully published to Kafka and consumed by Marks Service.

## Screenshots
See the screenshots folder for execution evidence.
