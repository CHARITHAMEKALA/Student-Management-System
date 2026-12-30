
package com.example.course.repository;

import com.example.course.entity.Enrollment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {

    boolean existsByStudentIdAndCourseId(Long studentId, Long courseId);

    List<Enrollment> findByStudentEmail(String studentEmail);

    List<Enrollment> findAllByOrderByEnrollmentDateDesc();
}
