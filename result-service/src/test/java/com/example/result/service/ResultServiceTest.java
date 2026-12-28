package com.example.result.service;

import com.example.result.entity.Result;
import com.example.result.repository.ResultRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ResultServiceTest {

    @Mock
    private ResultRepository repository;

    @InjectMocks
    private ResultService resultService;

    private Result createResult(int total, int obtained) {
        Result result = new Result();
        result.setStudentId(1L);
        result.setStudentName("Charitha");
        result.setCourseCode("CS101");
        result.setExamName("Internal Exam");
        result.setTotalMarks(total);
        result.setObtainedMarks(obtained);
        result.setResultDate(LocalDate.now());
        return result;
    }

    @Test
    void testSaveResult() {
        Result result = createResult(100, 95);
        when(repository.save(result)).thenReturn(result);

        Result saved = resultService.save(result);

        assertEquals("A+", saved.getGrade());
        verify(repository).save(result);
    }

    @Test
    void testGetAllResults() {
        when(repository.findAll()).thenReturn(List.of(createResult(100, 80)));

        List<Result> results = resultService.getAll();

        assertEquals(1, results.size());
        verify(repository).findAll();
    }

    @Test
    void testGetById() {
        Result result = createResult(100, 80);
        when(repository.findById(1L)).thenReturn(Optional.of(result));

        Optional<Result> found = resultService.getById(1L);

        assertTrue(found.isPresent());
        assertEquals(80, found.get().getObtainedMarks());
    }

    @Test
    void testGetByIdNotFound() {
        when(repository.findById(1L)).thenReturn(Optional.empty());

        Optional<Result> found = resultService.getById(1L);

        assertFalse(found.isPresent());
    }

    @Test
    void testUpdateResult() {
        Result result = createResult(100, 85);
        when(repository.save(result)).thenReturn(result);

        Result updated = resultService.update(1L, result);

        assertEquals(1L, updated.getId());
        assertEquals("A", updated.getGrade());
        verify(repository).save(result);
    }

    @Test
    void testDeleteResult() {
        resultService.delete(1L);

        verify(repository).deleteById(1L);
    }

    @Test
    void testGetStudentResults() {
        when(repository.findByStudentId(1L))
                .thenReturn(List.of(createResult(100, 75)));

        List<Result> results = resultService.getStudentResults(1L);

        assertEquals(1, results.size());
        verify(repository).findByStudentId(1L);
    }

    @Test
    void testPerformanceReport() {
        when(repository.findByStudentId(1L))
                .thenReturn(List.of(
                        createResult(100, 90),
                        createResult(100, 80)
                ));

        Map<String, Object> report =
                resultService.getStudentPerformanceReport(1L);

        assertEquals(2, report.get("totalExams"));
        assertEquals(200, report.get("totalMarks"));
        assertEquals(170, report.get("obtainedMarks"));
        assertEquals(85.0, report.get("averagePercentage"));
        assertEquals("A", report.get("overallGrade"));
    }

    @Test
    void testPerformanceReportWithNoResults() {
        when(repository.findByStudentId(1L)).thenReturn(List.of());

        Map<String, Object> report =
                resultService.getStudentPerformanceReport(1L);

        assertEquals(0, report.get("totalExams"));
        assertEquals(0.0, report.get("averagePercentage"));
        assertEquals("N/A", report.get("overallGrade"));
    }

    @Test
    void testInvalidMarks() {
        Result result = createResult(100, 120);

        assertThrows(IllegalArgumentException.class,
                () -> resultService.save(result));

        verify(repository, never()).save(any(Result.class));
    }
}