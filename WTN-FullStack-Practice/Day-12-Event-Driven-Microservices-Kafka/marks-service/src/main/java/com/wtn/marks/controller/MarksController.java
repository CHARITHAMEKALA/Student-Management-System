package com.wtn.marks.controller;

import com.wtn.marks.Marks;
import com.wtn.marks.service.MarksService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/marks")
public class MarksController {

    private final MarksService service;

    public MarksController(MarksService service) {
        this.service = service;
    }

    @PostMapping
    public Marks create(@RequestBody Marks marks) {
        return service.save(marks);
    }

    @GetMapping
    public List<Marks> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Marks getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PutMapping("/{id}")
    public Marks update(@PathVariable Long id, @RequestBody Marks marks) {
        return service.update(id, marks);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "Marks deleted successfully";
    }
}
