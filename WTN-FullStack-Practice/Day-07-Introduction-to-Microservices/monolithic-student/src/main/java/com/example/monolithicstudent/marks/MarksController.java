package com.example.monolithicstudent.marks;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/marks")
public class MarksController {

    private final MarksRepository repository;

    public MarksController(MarksRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Marks> getAllMarks() {
        return repository.findAll();
    }

    @PostMapping
    public Marks addMarks(@RequestBody Marks marks) {
        return repository.save(marks);
    }

    @GetMapping("/{id}")
    public Marks getMarks(@PathVariable Long id) {
        return repository.findById(id).orElseThrow();
    }

    @PutMapping("/{id}")
    public Marks updateMarks(@PathVariable Long id, @RequestBody Marks marks) {
        Marks existing = repository.findById(id).orElseThrow();
        existing.setStudentId(marks.getStudentId());
        existing.setSubject(marks.getSubject());
        existing.setScore(marks.getScore());
        return repository.save(existing);
    }

    @DeleteMapping("/{id}")
    public void deleteMarks(@PathVariable Long id) {
        repository.deleteById(id);
    }
}
