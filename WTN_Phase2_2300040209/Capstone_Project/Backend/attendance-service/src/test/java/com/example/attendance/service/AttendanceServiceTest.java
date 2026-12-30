package com.example.attendance.service;

import com.example.attendance.entity.Attendance;
import com.example.attendance.repository.AttendanceRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AttendanceServiceTest {

    @Mock
    private AttendanceRepository attendanceRepository;

    @InjectMocks
    private AttendanceService attendanceService;

    private Attendance createAttendance() {
        Attendance attendance = new Attendance();
        attendance.setStudentId(1L);
        attendance.setStudentName("Charitha");
        attendance.setCourseCode("CS101");
        attendance.setAttendanceDate(LocalDate.now());
        attendance.setStatus("Present");
        return attendance;
    }

    @Test
    void testSaveAttendance() {
        Attendance attendance = createAttendance();

        when(attendanceRepository.save(attendance)).thenReturn(attendance);

        Attendance result = attendanceService.saveAttendance(attendance);

        assertNotNull(result);
        assertEquals("Present", result.getStatus());
        verify(attendanceRepository).save(attendance);
    }

    @Test
    void testGetAllAttendance() {
        List<Attendance> records = List.of(createAttendance());

        when(attendanceRepository.findAll()).thenReturn(records);

        List<Attendance> result = attendanceService.getAllAttendance();

        assertEquals(1, result.size());
        verify(attendanceRepository).findAll();
    }

    @Test
    void testGetAttendanceById() {
        Attendance attendance = createAttendance();

        when(attendanceRepository.findById(1L))
                .thenReturn(Optional.of(attendance));

        Optional<Attendance> result = attendanceService.getAttendanceById(1L);

        assertTrue(result.isPresent());
        assertEquals(1L, result.get().getStudentId());
    }

    @Test
    void testGetAttendanceByIdNotFound() {
        when(attendanceRepository.findById(1L))
                .thenReturn(Optional.empty());

        Optional<Attendance> result = attendanceService.getAttendanceById(1L);

        assertFalse(result.isPresent());
    }

    @Test
    void testUpdateAttendance() {
        Attendance existing = createAttendance();
        Attendance updated = createAttendance();

        updated.setStatus("Absent");
        updated.setCourseCode("CS102");

        when(attendanceRepository.findById(1L))
                .thenReturn(Optional.of(existing));

        when(attendanceRepository.save(any(Attendance.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Attendance result = attendanceService.updateAttendance(1L, updated);

        assertEquals("Absent", result.getStatus());
        assertEquals("CS102", result.getCourseCode());
        verify(attendanceRepository).save(existing);
    }

    @Test
    void testCalculateAttendancePercentage() {
        when(attendanceRepository.countByStudentId(1L)).thenReturn(10L);
        when(attendanceRepository.countPresentByStudentId(1L)).thenReturn(8L);

        double result = attendanceService.calculateAttendancePercentage(1L);

        assertEquals(80.0, result);
    }

    @Test
    void testCalculateAttendancePercentageWhenNoRecords() {
        when(attendanceRepository.countByStudentId(1L)).thenReturn(0L);

        double result = attendanceService.calculateAttendancePercentage(1L);

        assertEquals(0.0, result);
        verify(attendanceRepository, never()).countPresentByStudentId(1L);
    }

    @Test
    void testDeleteAttendance() {
        doNothing().when(attendanceRepository).deleteById(1L);

        attendanceService.deleteAttendance(1L);

        verify(attendanceRepository).deleteById(1L);
    }
}