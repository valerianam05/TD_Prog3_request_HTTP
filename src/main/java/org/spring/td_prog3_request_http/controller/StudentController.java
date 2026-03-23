package org.spring.td_prog3_request_http.controller;

import org.spring.td_prog3_request_http.model.Student;
import org.spring.td_prog3_request_http.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentController {
    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping("/welcome")
    public ResponseEntity<String> welcome(@RequestParam(value = "name", required = false) String name) {
        if (name == null || name.trim().isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Le paramètre 'name' est obligatoire.");
        }
        return ResponseEntity.ok("Welcome " + name);
    }

    @PostMapping("/students")
    public ResponseEntity<?> addStudents(@RequestBody List<Student> newStudents) {
        try {
            List<Student> allStudents = studentService.addAll(newStudents);
            return ResponseEntity.status(HttpStatus.CREATED).body(allStudents);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Une erreur est survenue sur le serveur.");
        }
    }

    @GetMapping("/students")
    public ResponseEntity<?> getStudents(@RequestHeader(value = "Accept", required = false) String accept) {
        try {
            if (accept == null || accept.isEmpty() || accept.equals("*/*")) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                        .body("Erreur 400 : L'en-tête Accept est obligatoire.");
            }

            if (!accept.contains("text/plain") && !accept.contains("application/json")) {
                return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED)
                        .body("Erreur 501 : Format non supporté.");
            }

            List<Student> students = studentService.getAll();
            return ResponseEntity.ok(students);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Une erreur est survenue.");
        }
    }
}