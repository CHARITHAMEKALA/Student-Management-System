package student_advanced;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentRepository repository;
    private final DepartmentRepository departmentRepository;
    private final CourseRepository courseRepository;

    public StudentController(
            StudentRepository repository,
            DepartmentRepository departmentRepository,
            CourseRepository courseRepository) {
        this.repository = repository;
        this.departmentRepository = departmentRepository;
        this.courseRepository = courseRepository;
    }

    @GetMapping
    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable Integer id) {
        return repository.findById(id).orElse(null);
    }

    @PostMapping
    public Student addStudent(@RequestBody Student student) {
        return repository.save(student);
    }

    @PutMapping("/{id}")
    public Student updateStudent(@PathVariable Integer id,
                                 @RequestBody Student student) {
        student.setStudentId(id);
        return repository.save(student);
    }

    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable Integer id) {
        repository.deleteById(id);
        return "Student deleted successfully";
    }

    @GetMapping("/page")
    public Page<Student> getStudentsPage(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {
        return repository.findAll(PageRequest.of(page, size));
    }

    @GetMapping("/sort")
    public List<Student> sortStudents() {
        return repository.findAll(Sort.by("studentName").ascending());
    }

    @GetMapping("/department/{department}")
    public List<Student> getByDepartment(@PathVariable String department) {
        return repository.findByDepartment(department);
    }

    @GetMapping("/marks/{marks}")
    public List<Student> getByMarks(@PathVariable double marks) {
        return repository.findStudentsByMarks(marks);
    }

    @PostMapping("/with-department/{departmentId}")
    public Student addStudentWithDepartment(
            @PathVariable Integer departmentId,
            @RequestBody Student student) {

        Department department = departmentRepository.findById(departmentId)
                .orElseThrow(() -> new RuntimeException("Department not found"));

        student.setDepartmentDetails(department);
        return repository.save(student);
    }

    @PostMapping("/with-courses/{courseId}")
    public Student addStudentWithCourse(
            @PathVariable Integer courseId,
            @RequestBody Student student) {

        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        student.setCourses(List.of(course));
        return repository.save(student);
    }
}