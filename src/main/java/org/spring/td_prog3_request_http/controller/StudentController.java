package org.spring.td_prog3_request_http.controller;

import org.spring.td_prog3_request_http.model.Student;
import org.spring.td_prog3_request_http.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping(produces = "text/plain")
    public String addStudents(@RequestBody List<Student> newStudents) {
        studentService.addAll(newStudents);
        return studentService.getAllNames();
    }

    @GetMapping(produces = "text/plain")
    public ResponseEntity<String> getStudents(@RequestHeader(value = "Accept", required = false) String accept) {
        if (accept == null || accept.contains("text/plain") || accept.contains("*/*")) {
            return ResponseEntity.ok(studentService.getAllNames());
        }
        return ResponseEntity.status(HttpStatus.NOT_ACCEPTABLE).body("Format non supporté");
    }
}