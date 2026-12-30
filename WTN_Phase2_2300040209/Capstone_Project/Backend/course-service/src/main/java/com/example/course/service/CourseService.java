package com.example.course.service;

import com.example.course.entity.Course;
import com.example.course.repository.CourseRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CourseService {

    private static final Logger logger =
            LoggerFactory.getLogger(CourseService.class);

    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public Course saveCourse(Course course) {
        logger.info("Saving course: {}", course.getCourseName());
        Course saved = courseRepository.save(course);
        logger.info("Course saved successfully with ID: {}", saved.getId());
        return saved;
    }

    public List<Course> getAllCourses() {
        logger.info("Fetching all courses");
        return courseRepository.findAll();
    }

    public Optional<Course> getCourseById(Long id) {
        logger.info("Fetching course with ID: {}", id);
        return courseRepository.findById(id);
    }

    public Course updateCourse(Long id, Course course) {
        logger.info("Updating course with ID: {}", id);

        Course existing = courseRepository.findById(id)
                .orElseThrow(() -> {
                    logger.warn("Course not found with ID: {}", id);
                    return new RuntimeException("Course not found");
                });

        existing.setCourseCode(course.getCourseCode());
        existing.setCourseName(course.getCourseName());
        existing.setDescription(course.getDescription());
        existing.setDepartment(course.getDepartment());
        existing.setCredits(course.getCredits());
        existing.setFacultyName(course.getFacultyName());

        Course updated = courseRepository.save(existing);
        logger.info("Course updated successfully with ID: {}", id);
        return updated;
    }

    public void deleteCourse(Long id) {
        logger.info("Deleting course with ID: {}", id);
        courseRepository.deleteById(id);
        logger.info("Course deleted successfully with ID: {}", id);
    }
}