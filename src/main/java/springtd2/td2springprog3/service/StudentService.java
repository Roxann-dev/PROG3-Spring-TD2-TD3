package springtd2.td2springprog3.service;

import org.springframework.stereotype.Service;
import springtd2.td2springprog3.model.Student;

import java.util.ArrayList;
import java.util.List;

@Service
public class StudentService {
    private final List<Student> students = new ArrayList<>();

    public void addStudent(List<Student> newStudents) {
        students.addAll(newStudents);
    }

    public List<Student> getStudents() {
        return students;
    }
}
