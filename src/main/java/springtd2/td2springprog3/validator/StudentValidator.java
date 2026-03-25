package springtd2.td2springprog3.validator;

import org.springframework.stereotype.Component;
import springtd2.td2springprog3.exception.BadRequestException;
import springtd2.td2springprog3.model.Student;

import java.util.ArrayList;
import java.util.List;

@Component
public class StudentValidator {
    public void validateName(String name){
        if (name == null || name.isBlank()){
            throw new BadRequestException("Paramètre 'name' manquant ou vide");
        }
    }

    public void validateStudent(Student student) {
        if (student.getReference() == null || student.getReference().isBlank()) {
            throw new BadRequestException("NewStudent.reference cannot be null");
        }
        if (student.getFirstName() == null || student.getFirstName().isBlank()) {
            throw new BadRequestException("NewStudent.firstName cannot be null");
        }
        if (student.getLastName() == null || student.getLastName().isBlank()) {
            throw new BadRequestException("NewStudent.lastName cannot be null");
        }
    }

    public void validateAcceptHeader(String acceptHeader){
        if (acceptHeader == null || acceptHeader.isBlank()){
            throw new BadRequestException("Accept header manquant ou vide");
        }

        if (!acceptHeader.equals("text/plain") && !acceptHeader.equals("application/json")){
            throw new BadRequestException("Format non supporté");
        }
    }
}
