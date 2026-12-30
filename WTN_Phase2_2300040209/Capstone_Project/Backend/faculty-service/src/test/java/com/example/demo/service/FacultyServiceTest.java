
package com.example.demo.service;

import com.example.demo.entity.Faculty;
import com.example.demo.repository.FacultyRepository;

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
class FacultyServiceTest {

    @Mock
    private FacultyRepository facultyRepository;

    @InjectMocks
    private FacultyService facultyService;

    private Faculty faculty;

    @BeforeEach
    void setUp() {
        faculty = new Faculty();
        faculty.setName("Ramesh");
        faculty.setEmail("ramesh@gmail.com");
        faculty.setPhone("9876543210");
        faculty.setDepartment("ECE");
        faculty.setDesignation("Professor");
        faculty.setSubject("Electronics");
    }

    @Test
    void testSaveFaculty() {
        when(facultyRepository.save(faculty)).thenReturn(faculty);

        Faculty result = facultyService.saveFaculty(faculty);

        assertNotNull(result);
        assertEquals("Ramesh", result.getName());
        verify(facultyRepository).save(faculty);
    }

    @Test
    void testGetAllFaculty() {
        when(facultyRepository.findAll()).thenReturn(List.of(faculty));

        List<Faculty> result = facultyService.getAllFaculty();

        assertEquals(1, result.size());
        assertEquals("Ramesh", result.get(0).getName());
    }

    @Test
    void testGetFacultyById() {
        when(facultyRepository.findById(1L)).thenReturn(Optional.of(faculty));

        Faculty result = facultyService.getFacultyById(1L);

        assertEquals("Ramesh", result.getName());
    }

    @Test
    void testGetFacultyByIdNotFound() {
        when(facultyRepository.findById(2L)).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> facultyService.getFacultyById(2L)
        );

        assertEquals("Faculty not found", exception.getMessage());
    }

    @Test
    void testUpdateFaculty() {
        Faculty updatedFaculty = new Faculty();
        updatedFaculty.setName("Updated Ramesh");
        updatedFaculty.setEmail("updated@gmail.com");
        updatedFaculty.setPhone("9999999999");
        updatedFaculty.setDepartment("CSE");
        updatedFaculty.setDesignation("HOD");
        updatedFaculty.setSubject("Java");

        when(facultyRepository.findById(1L)).thenReturn(Optional.of(faculty));
        when(facultyRepository.save(any(Faculty.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Faculty result = facultyService.updateFaculty(1L, updatedFaculty);

        assertEquals("Updated Ramesh", result.getName());
        assertEquals("updated@gmail.com", result.getEmail());
        assertEquals("9999999999", result.getPhone());
        assertEquals("CSE", result.getDepartment());
        assertEquals("HOD", result.getDesignation());
        assertEquals("Java", result.getSubject());
    }

    @Test
    void testDeleteFaculty() {
        when(facultyRepository.findById(1L)).thenReturn(Optional.of(faculty));

        facultyService.deleteFaculty(1L);

        verify(facultyRepository).delete(faculty);
    }
}
