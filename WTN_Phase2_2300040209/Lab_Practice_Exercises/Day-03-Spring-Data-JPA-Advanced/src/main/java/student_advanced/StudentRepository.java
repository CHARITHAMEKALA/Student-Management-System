package student_advanced;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface StudentRepository extends JpaRepository<Student, Integer> {

    // Retrieve students by department
    List<Student> findByDepartment(String department);

    // Pagination
    Page<Student> findAll(Pageable pageable);

    // Sorting
    List<Student> findAll(Sort sort);

    // JPQL query to retrieve students by marks
    @Query("SELECT s FROM Student s WHERE s.marks > :marks")
    List<Student> findStudentsByMarks(@Param("marks") double marks);

    // JPQL query to retrieve students by department
    @Query("SELECT s FROM Student s WHERE s.department = :department")
    List<Student> findStudentsByDepartment(@Param("department") String department);
}