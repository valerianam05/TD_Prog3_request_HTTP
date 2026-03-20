package org.spring.td_prog3_request_http.controller;

import org.spring.td_prog3_request_http.model.Student;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@RestController
public class StudentController {
    private List<Student> studentsList = new ArrayList<Student>();

    @GetMapping("/welcome")
    public String welcome(@RequestParam(name = "name") String name) {
        return "Welcome " + name;
    }

    @PostMapping("/students")
    public String addStudents(@RequestBody List<Student> newStudents) {
        studentsList.addAll(newStudents);
        return studentsList.stream()
                .map(s -> s.getReferences() + " - " + s.getName() + " " + s.getLastName() + " " + s.getAge() + " ans")
                .collect(Collectors.joining(" , "));
    }

}
