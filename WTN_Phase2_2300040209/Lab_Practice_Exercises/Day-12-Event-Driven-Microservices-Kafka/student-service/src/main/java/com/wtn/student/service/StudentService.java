package com.wtn.student.service;

import com.wtn.student.Student;
import com.wtn.student.kafka.StudentEventProducer;
import com.wtn.student.repository.StudentRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class StudentService {

    private final StudentRepository repository;
    private final StudentEventProducer eventProducer;

    public StudentService(StudentRepository repository,
                          StudentEventProducer eventProducer) {
        this.repository = repository;
        this.eventProducer = eventProducer;
    }

    public Student save(Student student) {
        Student savedStudent = repository.save(student);
        eventProducer.sendStudentRegistered(savedStudent);
        return savedStudent;
    }

    public List<Student> getAll() {
        return repository.findAll();
    }

    public Student getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));
    }

    public Student update(Long id, Student student) {
        Student existing = getById(id);
        existing.setStudentName(student.getStudentName());
        existing.setEmail(student.getEmail());
        existing.setDepartment(student.getDepartment());
        return repository.save(existing);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
