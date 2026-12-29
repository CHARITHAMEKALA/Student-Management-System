package com.wtn.student.controller;

import com.wtn.student.Student;
import com.wtn.student.service.StudentService;
import com.wtn.student.service.CourseClientService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService service;
    private final CourseClientService courseClient;

    public StudentController(StudentService service, CourseClientService courseClient) {
        this.service = service;
        this.courseClient = courseClient;
    }

    @PostMapping
    public Student create(@RequestBody Student student) {
        return service.save(student);
    }

    @GetMapping
    public List<Student> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Student getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PutMapping("/{id}")
    public Student update(@PathVariable Long id, @RequestBody Student student) {
        return service.update(id, student);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "Student deleted successfully";
    }

    @GetMapping("/courses")
    public String getCourses() {
        return courseClient.getCourses();
    }

    @GetMapping("/circuit-breaker-state")
    public String getCircuitBreakerState() {
        return courseClient.getCircuitBreakerState();
    }
}
