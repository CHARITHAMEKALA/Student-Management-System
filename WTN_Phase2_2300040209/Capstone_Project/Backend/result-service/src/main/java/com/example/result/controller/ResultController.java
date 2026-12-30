
package com.example.result.controller;

import com.example.result.entity.Result;
import com.example.result.service.ResultService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.Map;

@RestController
@RequestMapping("/results")

public class ResultController {

    private final ResultService service;

    public ResultController(ResultService service) {
        this.service = service;
    }

    @PostMapping
    public Result create(@Valid @RequestBody Result result) {
        return service.save(result);
    }

    @GetMapping
    public List<Result> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Optional<Result> getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @GetMapping("/student/{studentId}")
    public List<Result> getStudentResults(@PathVariable Long studentId) {
        return service.getStudentResults(studentId);
    }

    @GetMapping("/report/{studentId}")
    public Map<String, Object> getStudentPerformanceReport(
            @PathVariable Long studentId) {
        return service.getStudentPerformanceReport(studentId);
    }

    @PutMapping("/{id}")
    public Result update(@PathVariable Long id,
                         @Valid @RequestBody Result result) {
        return service.update(id, result);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "Result deleted successfully";
    }
}
