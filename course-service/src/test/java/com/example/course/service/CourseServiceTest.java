package com.example.course.service;

import com.example.course.entity.Course;
import com.example.course.repository.CourseRepository;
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
class CourseServiceTest {

    @Mock
    private CourseRepository courseRepository;

    @InjectMocks
    private CourseService courseService;

    private Course createCourse() {
        Course course = new Course();
        course.setCourseCode("CS101");
        course.setCourseName("Java Programming");
        course.setDescription("Java course");
        course.setDepartment("CSE");
        course.setCredits(4);
        course.setFacultyName("Ramesh");
        return course;
    }

    @Test
    void testSaveCourse() {
        Course course = createCourse();

        when(courseRepository.save(course)).thenReturn(course);

        Course result = courseService.saveCourse(course);

        assertNotNull(result);
        assertEquals("CS101", result.getCourseCode());
        verify(courseRepository).save(course);
    }

    @Test
    void testGetAllCourses() {
        List<Course> courses = List.of(createCourse());

        when(courseRepository.findAll()).thenReturn(courses);

        List<Course> result = courseService.getAllCourses();

        assertEquals(1, result.size());
        verify(courseRepository).findAll();
    }

    @Test
    void testGetCourseById() {
        Course course = createCourse();

        when(courseRepository.findById(1L))
                .thenReturn(Optional.of(course));

        Optional<Course> result = courseService.getCourseById(1L);

        assertTrue(result.isPresent());
        assertEquals("CS101", result.get().getCourseCode());
    }

    @Test
    void testGetCourseByIdNotFound() {
        when(courseRepository.findById(1L))
                .thenReturn(Optional.empty());

        Optional<Course> result = courseService.getCourseById(1L);

        assertFalse(result.isPresent());
    }

    @Test
    void testUpdateCourse() {
        Course existing = createCourse();
        Course updated = createCourse();

        updated.setCourseName("Advanced Java");
        updated.setCredits(5);

        when(courseRepository.findById(1L))
                .thenReturn(Optional.of(existing));

        when(courseRepository.save(any(Course.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Course result = courseService.updateCourse(1L, updated);

        assertEquals("Advanced Java", result.getCourseName());
        assertEquals(5, result.getCredits());
        verify(courseRepository).save(existing);
    }

    @Test
    void testDeleteCourse() {
        doNothing().when(courseRepository).deleteById(1L);

        courseService.deleteCourse(1L);

        verify(courseRepository).deleteById(1L);
    }
}