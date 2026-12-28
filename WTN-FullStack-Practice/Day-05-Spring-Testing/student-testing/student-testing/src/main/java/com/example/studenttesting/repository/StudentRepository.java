
package com.example.studenttesting.repository;

import com.example.studenttesting.model.Student;
import java.util.List;
import java.util.Optional;

public interface StudentRepository {

    Student save(Student student);

    Optional<Student> findById(int id);

    List<Student> findAll();

    void deleteById(int id);
}
