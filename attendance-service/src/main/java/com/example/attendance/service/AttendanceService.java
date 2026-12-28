package com.example.attendance.service;

import com.example.attendance.entity.Attendance;
import com.example.attendance.repository.AttendanceRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AttendanceService {

    private static final Logger logger =
            LoggerFactory.getLogger(AttendanceService.class);

    private final AttendanceRepository attendanceRepository;

    public AttendanceService(AttendanceRepository attendanceRepository) {
        this.attendanceRepository = attendanceRepository;
    }

    public Attendance saveAttendance(Attendance attendance) {
        logger.info("Saving attendance for student ID: {}", attendance.getStudentId());
        Attendance saved = attendanceRepository.save(attendance);
        logger.info("Attendance saved successfully with ID: {}", saved.getId());
        return saved;
    }

    public List<Attendance> getAllAttendance() {
        logger.info("Fetching all attendance records");
        return attendanceRepository.findAll();
    }

    public Optional<Attendance> getAttendanceById(Long id) {
        logger.info("Fetching attendance with ID: {}", id);
        return attendanceRepository.findById(id);
    }

    public Attendance updateAttendance(Long id, Attendance attendance) {
        logger.info("Updating attendance with ID: {}", id);

        Attendance existing = attendanceRepository.findById(id)
                .orElseThrow(() -> {
                    logger.warn("Attendance not found with ID: {}", id);
                    return new RuntimeException("Attendance not found");
                });

        existing.setStudentId(attendance.getStudentId());
        existing.setStudentName(attendance.getStudentName());
        existing.setCourseCode(attendance.getCourseCode());
        existing.setAttendanceDate(attendance.getAttendanceDate());
        existing.setStatus(attendance.getStatus());

        Attendance updated = attendanceRepository.save(existing);
        logger.info("Attendance updated successfully with ID: {}", id);
        return updated;
    }

    public double calculateAttendancePercentage(Long studentId) {
        logger.info("Calculating attendance percentage for student ID: {}", studentId);

        long total = attendanceRepository.countByStudentId(studentId);

        if (total == 0) {
            logger.info("No attendance records found for student ID: {}", studentId);
            return 0.0;
        }

        long present = attendanceRepository.countPresentByStudentId(studentId);

        double percentage = Math.round((present * 10000.0) / total) / 100.0;

        logger.info("Attendance percentage for student ID {}: {}%",
                studentId, percentage);

        return percentage;
    }

    public void deleteAttendance(Long id) {
        logger.info("Deleting attendance with ID: {}", id);
        attendanceRepository.deleteById(id);
        logger.info("Attendance deleted successfully with ID: {}", id);
    }
}