package com.example.student.service;

import com.example.student.entity.Student;
import com.example.student.repository.StudentRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private static final Logger logger =
            LoggerFactory.getLogger(StudentService.class);

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student saveStudent(Student student) {
        logger.info("Saving student: {}", student.getName());
        Student saved = studentRepository.save(student);
        logger.info("Student saved successfully with ID: {}", saved.getId());
        return saved;
    }

    public List<Student> getAllStudents() {
        logger.info("Fetching all students");
        return studentRepository.findAll();
    }

    public Student getStudentById(Long id) {
        logger.info("Fetching student with ID: {}", id);
        return studentRepository.findById(id)
                .orElseThrow(() -> {
                    logger.warn("Student not found with ID: {}", id);
                    return new RuntimeException("Student not found");
                });
    }

    public Student getStudentByEmail(String email) {
        logger.info("Fetching student with email: {}", email);
        return studentRepository.findFirstByEmail(email)
                .orElseThrow(() -> {
                    logger.warn("Student not found with email: {}", email);
                    return new RuntimeException("Student not found");
                });
    }

    public Student updateStudent(Long id, Student student) {
        logger.info("Updating student with ID: {}", id);
        Student existing = getStudentById(id);
        existing.setName(student.getName());
        existing.setEmail(student.getEmail());
        existing.setPhone(student.getPhone());
        existing.setDepartment(student.getDepartment());
        existing.setYear(student.getYear());

        Student updated = studentRepository.save(existing);
        logger.info("Student updated successfully with ID: {}", id);
        return updated;
    }

    public void deleteStudent(Long id) {
        logger.info("Deleting student with ID: {}", id);
        studentRepository.delete(getStudentById(id));
        logger.info("Student deleted successfully with ID: {}", id);
    }
}