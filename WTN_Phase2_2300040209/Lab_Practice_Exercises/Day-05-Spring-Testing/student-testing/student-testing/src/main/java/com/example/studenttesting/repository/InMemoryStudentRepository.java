
package com.example.studenttesting.repository;

import com.example.studenttesting.model.Student;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

@Repository
public class InMemoryStudentRepository implements StudentRepository {

    private final ConcurrentHashMap<Integer, Student> students =
            new ConcurrentHashMap<>();

    private final AtomicInteger idGenerator = new AtomicInteger(1);

    @Override
    public Student save(Student student) {

        if (student.getId() == 0) {
            student.setId(idGenerator.getAndIncrement());
        }

        students.put(student.getId(), student);

        return student;
    }

    @Override
    public Optional<Student> findById(int id) {
        return Optional.ofNullable(students.get(id));
    }

    @Override
    public List<Student> findAll() {
        return new ArrayList<>(students.values());
    }

    @Override
    public void deleteById(int id) {
        students.remove(id);
    }
}
