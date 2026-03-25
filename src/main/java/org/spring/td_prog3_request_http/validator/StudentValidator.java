package org.spring.td_prog3_request_http.validator;

import org.spring.td_prog3_request_http.exception.BadRequestException;
import org.spring.td_prog3_request_http.model.Student;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class StudentValidator {
    public void validate(List<Student> students) {
        for (Student student : students) {
            if (student.getReference() == null || student.getReference().isBlank()) {
                throw new BadRequestException("La référence de l'étudiant est obligatoire.");
            }
            if (student.getName() == null || student.getName().isBlank()) {
                throw new BadRequestException("Le prénom de l'étudiant est obligatoire.");
            }
            if (student.getLastName() == null || student.getLastName().isBlank()) {
                throw new BadRequestException("Le nom de l'étudiant est obligatoire.");
            }
        }
    }
}
