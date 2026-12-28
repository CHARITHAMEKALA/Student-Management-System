package student_jpa;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentRepository repository;

    public StudentController(StudentRepository repository) {
        this.repository = repository;
    }

    // Save student
    @PostMapping
    public Student addStudent(@RequestBody Student student) {
        return repository.save(student);
    }

    // Get all students
    @GetMapping
    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    // Get student by ID
    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable Integer id) {
        return repository.findById(id).orElse(null);
    }

    // Update student
    @PutMapping("/{id}")
    public Student updateStudent(@PathVariable Integer id,
                                 @RequestBody Student updatedStudent) {

        Student student = repository.findById(id).orElse(null);

        if (student != null) {
            student.setStudentName(updatedStudent.getStudentName());
            student.setDepartment(updatedStudent.getDepartment());
            student.setEmail(updatedStudent.getEmail());
            student.setMarks(updatedStudent.getMarks());

            return repository.save(student);
        }

        return null;
    }

    // Delete student
    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable Integer id) {

        if (repository.existsById(id)) {
            repository.deleteById(id);
            return "Student deleted successfully";
        }

        return "Student not found";
    }

    // Find by department
    @GetMapping("/department/{department}")
    public List<Student> findByDepartment(@PathVariable String department) {
        return repository.findByDepartment(department);
    }

    // Find by name
    @GetMapping("/name/{name}")
    public List<Student> findByStudentName(@PathVariable String name) {
        return repository.findByStudentName(name);
    }

    // Find marks greater than
    @GetMapping("/marks/{marks}")
    public List<Student> findByMarksGreaterThan(@PathVariable double marks) {
        return repository.findByMarksGreaterThan(marks);
    }
}