package org.spring.td_prog3_request_http.service;

import org.spring.td_prog3_request_http.model.Student;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class StudentService {
    private List<Student> students = new ArrayList<>();

    public void addAll(List<Student> newStudents) {
        this.students.addAll(newStudents);
    }

    public String getAllNames() {
        String names = "";
        for (Student s : students) {
            names += s.getName() + " " + s.getFirstName() + ", ";
        }
        if (!names.isEmpty()) {
            names = names.substring(0, names.length() - 2);
        }
        return names;
    }
}