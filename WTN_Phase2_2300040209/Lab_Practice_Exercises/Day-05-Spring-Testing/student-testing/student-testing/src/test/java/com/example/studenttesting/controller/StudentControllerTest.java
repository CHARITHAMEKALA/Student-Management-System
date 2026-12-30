
package com.example.studenttesting.controller;

import com.example.studenttesting.model.Student;
import com.example.studenttesting.service.StudentService;

import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(StudentController.class)
@AutoConfigureMockMvc
class StudentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private StudentService studentService;

    // Test create student API
    @Test
    void testCreateStudent() throws Exception {

        Student student = new Student(
                1, "Charitha", "ECE",
                "charitha@gmail.com", 90
        );

        when(studentService.createStudent(any(Student.class)))
                .thenReturn(student);

        mockMvc.perform(post("/students")
                .contentType("application/json")
                .content("""
                        {
                            "id": 1,
                            "studentName": "Charitha",
                            "department": "ECE",
                            "email": "charitha@gmail.com",
                            "marks": 90
                        }
                        """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.studentName").value("Charitha"));
    }

    // Test get all students API
    @Test
    void testGetAllStudents() throws Exception {

        List<Student> students = List.of(
                new Student(1, "Charitha", "ECE",
                        "charitha@gmail.com", 90)
        );

        when(studentService.getAllStudents()).thenReturn(students);

        mockMvc.perform(get("/students"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].studentName").value("Charitha"));
    }

    // Test get student by ID API
    @Test
    void testGetStudentById() throws Exception {

        Student student = new Student(
                1, "Charitha", "ECE",
                "charitha@gmail.com", 90
        );

        when(studentService.getStudentById(1)).thenReturn(student);

        mockMvc.perform(get("/students/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.studentName").value("Charitha"));
    }

    // Test delete student API
    @Test
    void testDeleteStudent() throws Exception {

        doNothing().when(studentService).deleteStudent(1);

        mockMvc.perform(delete("/students/1"))
                .andExpect(status().isOk())
                .andExpect(content().string("Student deleted successfully"));

        verify(studentService).deleteStudent(1);
    }
}
