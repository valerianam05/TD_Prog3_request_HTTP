package org.spring.td_prog3_request_http.service;

import org.spring.td_prog3_request_http.model.Student;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class StudentService {
    private List<Student> students = new ArrayList<>();

    public List<Student> addAll(List<Student> newStudents) throws Exception {
        try {
            this.students.addAll(newStudents);
            return this.students;
        } catch (Exception e) {
            throw new Exception("Erreur lors de l'ajout des étudiants");
        }
    }

    public List<Student> getAll() throws Exception {
        try {
            return this.students;
        } catch (Exception e) {
            throw new Exception("Erreur lors de la récupération des étudiants");
        }
    }
}
