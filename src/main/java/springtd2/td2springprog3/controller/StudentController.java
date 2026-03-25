package springtd2.td2springprog3.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import springtd2.td2springprog3.model.Student;
import springtd2.td2springprog3.service.StudentService;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@RestController
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping("students")
    public ResponseEntity<List<Student>> addStudent(@RequestBody List<Student> newStudents) {
        if (newStudents.size() == 0 || newStudents == null) {

        }

    }

}