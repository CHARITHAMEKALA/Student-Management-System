
package com.example.student.service;

import com.example.student.entity.Student;
import com.example.student.repository.StudentRepository;

import org.junit.jupiter.api.BeforeEach;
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

    private Student student;

    @BeforeEach
    void setUp() {
        student = new Student();
        student.setId(1L);
        student.setName("Charitha");
        student.setEmail("charitha@gmail.com");
        student.setPhone("9876543210");
        student.setDepartment("ECE");
        student.setYear("4");
    }

    @Test
    void testSaveStudent() {
        when(studentRepository.save(student)).thenReturn(student);

        Student result = studentService.saveStudent(student);

        assertNotNull(result);
        assertEquals("Charitha", result.getName());
        verify(studentRepository).save(student);
    }

    @Test
    void testGetAllStudents() {
        when(studentRepository.findAll()).thenReturn(List.of(student));

        List<Student> result = studentService.getAllStudents();

        assertEquals(1, result.size());
        assertEquals("Charitha", result.get(0).getName());
    }

    @Test
    void testGetStudentById() {
        when(studentRepository.findById(1L)).thenReturn(Optional.of(student));

        Student result = studentService.getStudentById(1L);

        assertEquals("Charitha", result.getName());
    }

    @Test
    void testGetStudentByIdNotFound() {
        when(studentRepository.findById(2L)).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> studentService.getStudentById(2L)
        );

        assertEquals("Student not found", exception.getMessage());
    }

    @Test
    void testGetStudentByEmail() {
        when(studentRepository.findFirstByEmail("charitha@gmail.com"))
                .thenReturn(Optional.of(student));

        Student result = studentService.getStudentByEmail("charitha@gmail.com");

        assertEquals("Charitha", result.getName());
    }

    @Test
    void testGetStudentByEmailNotFound() {
        when(studentRepository.findFirstByEmail("unknown@gmail.com"))
                .thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> studentService.getStudentByEmail("unknown@gmail.com")
        );

        assertEquals("Student not found", exception.getMessage());
    }

    @Test
    void testUpdateStudent() {
        Student updatedStudent = new Student();
        updatedStudent.setName("Charitha Updated");
        updatedStudent.setEmail("updated@gmail.com");
        updatedStudent.setPhone("9999999999");
        updatedStudent.setDepartment("CSE");
        updatedStudent.setYear("3");

        when(studentRepository.findById(1L)).thenReturn(Optional.of(student));
        when(studentRepository.save(any(Student.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Student result = studentService.updateStudent(1L, updatedStudent);

        assertEquals("Charitha Updated", result.getName());
        assertEquals("updated@gmail.com", result.getEmail());
        assertEquals("9999999999", result.getPhone());
        assertEquals("CSE", result.getDepartment());
        assertEquals("3", result.getYear());
    }

    @Test
    void testDeleteStudent() {
        when(studentRepository.findById(1L)).thenReturn(Optional.of(student));

        studentService.deleteStudent(1L);

        verify(studentRepository).delete(student);
    }
}
