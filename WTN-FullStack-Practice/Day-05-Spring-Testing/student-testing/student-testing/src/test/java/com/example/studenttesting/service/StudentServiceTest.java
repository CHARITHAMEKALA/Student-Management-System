
package com.example.studenttesting.service;

import com.example.studenttesting.model.Student;
import com.example.studenttesting.repository.StudentRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class StudentServiceTest {

    @Mock
    private StudentRepository studentRepository;

    @InjectMocks
    private StudentService studentService;

    // Test student creation
    @Test
    void testCreateStudent() {

        Student student = new Student(
                1, "Charitha", "ECE",
                "charitha@gmail.com", 90
        );

        when(studentRepository.save(student)).thenReturn(student);

        Student result = studentService.createStudent(student);

        assertNotNull(result);
        assertEquals("Charitha", result.getStudentName());

        verify(studentRepository, times(1)).save(student);
    }

    // Test student retrieval
    @Test
    void testGetStudentById() {

        Student student = new Student(
                1, "Charitha", "ECE",
                "charitha@gmail.com", 90
        );

        when(studentRepository.findById(1))
                .thenReturn(Optional.of(student));

        Student result = studentService.getStudentById(1);

        assertEquals(1, result.getId());
        assertEquals("Charitha", result.getStudentName());

        verify(studentRepository).findById(1);
    }

    // Test student not found
    @Test
    void testStudentNotFound() {

        when(studentRepository.findById(10))
                .thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> studentService.getStudentById(10)
        );

        assertEquals("Student not found with ID: 10",
                exception.getMessage());
    }

    // Test get all students
    @Test
    void testGetAllStudents() {

        List<Student> students = List.of(
                new Student(1, "Charitha", "ECE",
                        "charitha@gmail.com", 90),
                new Student(2, "Poojitha", "CSE",
                        "poojitha@gmail.com", 85)
        );

        when(studentRepository.findAll()).thenReturn(students);

        List<Student> result = studentService.getAllStudents();

        assertEquals(2, result.size());
        verify(studentRepository).findAll();
    }

    // Test student deletion
    @Test
    void testDeleteStudent() {

        Student student = new Student(
                1, "Charitha", "ECE",
                "charitha@gmail.com", 90
        );

        when(studentRepository.findById(1))
                .thenReturn(Optional.of(student));

        studentService.deleteStudent(1);

        verify(studentRepository).findById(1);
        verify(studentRepository).deleteById(1);
    }
}
