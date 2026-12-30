package com.example.demo.service;

import com.example.demo.entity.Faculty;
import com.example.demo.repository.FacultyRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FacultyService {

    private static final Logger logger =
            LoggerFactory.getLogger(FacultyService.class);

    private final FacultyRepository facultyRepository;

    public FacultyService(FacultyRepository facultyRepository) {
        this.facultyRepository = facultyRepository;
    }

    public Faculty saveFaculty(Faculty faculty) {
        logger.info("Saving faculty: {}", faculty.getName());
        Faculty saved = facultyRepository.save(faculty);
        logger.info("Faculty saved successfully with ID: {}", saved.getId());
        return saved;
    }

    public List<Faculty> getAllFaculty() {
        logger.info("Fetching all faculty records");
        return facultyRepository.findAll();
    }

    public Faculty getFacultyById(Long id) {
        logger.info("Fetching faculty with ID: {}", id);
        return facultyRepository.findById(id)
                .orElseThrow(() -> {
                    logger.warn("Faculty not found with ID: {}", id);
                    return new RuntimeException("Faculty not found");
                });
    }

    public Faculty updateFaculty(Long id, Faculty faculty) {
        logger.info("Updating faculty with ID: {}", id);

        Faculty existing = getFacultyById(id);

        existing.setName(faculty.getName());
        existing.setEmail(faculty.getEmail());
        existing.setPhone(faculty.getPhone());
        existing.setDepartment(faculty.getDepartment());
        existing.setDesignation(faculty.getDesignation());
        existing.setSubject(faculty.getSubject());

        Faculty updated = facultyRepository.save(existing);
        logger.info("Faculty updated successfully with ID: {}", id);
        return updated;
    }

    public void deleteFaculty(Long id) {
        logger.info("Deleting faculty with ID: {}", id);
        facultyRepository.delete(getFacultyById(id));
        logger.info("Faculty deleted successfully with ID: {}", id);
    }
}