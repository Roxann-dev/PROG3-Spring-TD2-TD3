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

    @GetMapping("/welcome")
    public ResponseEntity<String> welcome(@RequestParam(required = false) String name) {
            if (name == null || name.isBlank()) {
                return ResponseEntity
                        .status(HttpStatus.BAD_REQUEST)
                        .body("Paramètre 'name' manquant ou vide");
            }
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body("Welcome " + name);
    }

    @PostMapping("students")
    public ResponseEntity<?> addStudent(@RequestBody List<Student> newStudents) {
        try {
            studentService.addStudent(newStudents);
            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(studentService.getStudents());
        } catch (Exception e) {
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Something went wrong");
        }
    }

    @GetMapping("/students")
    public ResponseEntity<?> getStudents(@RequestHeader(value = "Accept", required = false) String acceptHeader) {
        try {
            if (acceptHeader == null || acceptHeader.isBlank()) {
                return ResponseEntity
                        .status(HttpStatus.BAD_REQUEST)
                        .body("En-tête 'Accept' manquant");
            }

            if (acceptHeader.equals("text/plain")) {
                return ResponseEntity
                        .status(HttpStatus.OK)
                        .body(studentService.getStudents().stream().map(Student::toString).collect(Collectors.joining(", ")));
            }

            if (acceptHeader.equals("application/json")) {
                return ResponseEntity
                        .status(HttpStatus.OK)
                        .body(studentService.getStudents());
            }

            return ResponseEntity
                    .status(HttpStatus.NOT_IMPLEMENTED)
                    .body("Format non supporté");

        } catch (Exception e) {
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .build();
        }
    }

}