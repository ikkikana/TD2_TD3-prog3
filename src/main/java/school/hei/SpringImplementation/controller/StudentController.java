package school.hei.SpringImplementation.controller;



import school.hei.SpringImplementation.model.Student;
import school.hei.SpringImplementation.service.StudentService;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpServletRequest;

import java.util.List;
import java.util.stream.Collectors;

@RestController
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping("/welcome")
    public String welcome(@RequestParam String name) {
        return "Welcome " + name;
    }

    // B)
    @PostMapping("/students")
    public String addStudents(@RequestBody List<Student> students) {
        List<Student> allStudents = studentService.addStudents(students);

        return allStudents.stream()
                .map(s -> s.getFirstName() + " " + s.getLastName())
                .collect(Collectors.joining(", "));
    }

    // C)
    @GetMapping("/students")
    public String getStudents(HttpServletRequest request) {
        String accept = request.getHeader("Accept");

        if (accept == null || accept.equals("text/plain")) {
            return studentService.getStudents().stream()
                    .map(s -> s.getFirstName() + " " + s.getLastName())
                    .collect(Collectors.joining(", "));
        } else {
            return "Format non supporter.";
        }
    }
}