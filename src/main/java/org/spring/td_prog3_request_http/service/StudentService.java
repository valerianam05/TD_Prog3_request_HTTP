package org.spring.td_prog3_request_http.service;

import org.spring.td_prog3_request_http.model.Student;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class StudentService {
    private final List<Student> studentsInMemory = new ArrayList<>();

    public List<Student> addAll(List<Student> newStudents) {
        studentsInMemory.addAll(newStudents);
        return studentsInMemory;
    }

    public List<Student> getAll() {
        return studentsInMemory;
    }
}