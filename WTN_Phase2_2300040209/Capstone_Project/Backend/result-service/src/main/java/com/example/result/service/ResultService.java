package com.example.result.service;

import com.example.result.entity.Result;
import com.example.result.repository.ResultRepository;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class ResultService {

    private final ResultRepository repository;

    public ResultService(ResultRepository repository) {
        this.repository = repository;
    }

    public Result save(Result result) {
        validateMarks(result);
        result.setGrade(calculateGrade(result));
        return repository.save(result);
    }

    public List<Result> getAll() {
        return repository.findAll();
    }

    public Optional<Result> getById(Long id) {
        return repository.findById(id);
    }

    public Result update(Long id, Result result) {
        validateMarks(result);
        result.setId(id);
        result.setGrade(calculateGrade(result));
        return repository.save(result);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }

    public List<Result> getStudentResults(Long studentId) {
        return repository.findByStudentId(studentId);
    }

    public Map<String, Object> getStudentPerformanceReport(Long studentId) {
        List<Result> results = repository.findByStudentId(studentId);

        Map<String, Object> report = new HashMap<>();

        int totalMarks = 0;
        int obtainedMarks = 0;

        for (Result result : results) {
            totalMarks += result.getTotalMarks();
            obtainedMarks += result.getObtainedMarks();
        }

        double averagePercentage = totalMarks == 0
                ? 0.0
                : (obtainedMarks * 100.0) / totalMarks;

        String overallGrade = results.isEmpty()
                ? "N/A"
                : calculateGrade(averagePercentage);

        report.put("totalExams", results.size());
        report.put("totalMarks", totalMarks);
        report.put("obtainedMarks", obtainedMarks);
        report.put("averagePercentage", averagePercentage);
        report.put("overallGrade", overallGrade);

        return report;
    }

    private void validateMarks(Result result) {
        if (result.getTotalMarks() == null
                || result.getObtainedMarks() == null
                || result.getTotalMarks() < 1
                || result.getObtainedMarks() < 0
                || result.getObtainedMarks() > result.getTotalMarks()) {
            throw new IllegalArgumentException("Invalid marks");
        }
    }

    private String calculateGrade(Result result) {
        double percentage = result.getObtainedMarks() * 100.0
                / result.getTotalMarks();

        return calculateGrade(percentage);
    }

    private String calculateGrade(double percentage) {
        if (percentage >= 90) return "A+";
        if (percentage >= 80) return "A";
        if (percentage >= 70) return "B";
        if (percentage >= 60) return "C";
        if (percentage >= 50) return "D";
        return "F";
    }
}