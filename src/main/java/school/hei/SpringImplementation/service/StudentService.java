package school.hei.SpringImplementation.service;

import org.springframework.stereotype.Service;
import school.hei.SpringImplementation.model.Student;

import java.util.ArrayList;
import java.util.List;

@Service
public class StudentService {

    private final List<Student> students = new ArrayList<>();

    public List<Student> addStudents(List<Student> newStudents) {
        students.addAll(newStudents);
        return students;
    }

    public List<Student> getStudents() {
        return students;
    }
}
