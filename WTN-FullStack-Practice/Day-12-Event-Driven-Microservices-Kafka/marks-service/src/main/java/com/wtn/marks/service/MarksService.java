package com.wtn.marks.service;

import com.wtn.marks.Marks;
import com.wtn.marks.repository.MarksRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MarksService {

    private final MarksRepository repository;

    public MarksService(MarksRepository repository) {
        this.repository = repository;
    }

    public Marks save(Marks marks) {
        return repository.save(marks);
    }

    public List<Marks> getAll() {
        return repository.findAll();
    }

    public Marks getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Marks not found"));
    }

    public Marks update(Long id, Marks marks) {
        Marks existing = getById(id);
        existing.setStudentId(marks.getStudentId());
        existing.setSubject(marks.getSubject());
        existing.setScore(marks.getScore());
        return repository.save(existing);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
