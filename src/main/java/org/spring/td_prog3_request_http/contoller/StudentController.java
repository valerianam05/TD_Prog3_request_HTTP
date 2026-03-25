package org.spring.td_prog3_request_http.contoller;

import org.spring.td_prog3_request_http.exception.BadRequestException;
import org.spring.td_prog3_request_http.model.Student;
import org.spring.td_prog3_request_http.service.StudentService;
import org.spring.td_prog3_request_http.validator.StudentValidator;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class StudentController {
    private final StudentService studentService;
    private final StudentValidator studentValidator;

    public StudentController(StudentService studentService, StudentValidator studentValidator) {
        this.studentService = studentService;
        this.studentValidator = studentValidator;
    }

    @PostMapping("/students")
    public ResponseEntity<?> addStudents(@RequestBody List<Student> newStudents) {
        try {
            studentValidator.validate(newStudents);

            List<Student> allStudents = studentService.addAll(newStudents);
            return ResponseEntity.status(HttpStatus.CREATED).body(allStudents);

        } catch (BadRequestException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Erreur serveur.");
        }
    }

    @GetMapping("/students")
    public List<Student> getAll() {
        return studentService.getAll();
    }
}
