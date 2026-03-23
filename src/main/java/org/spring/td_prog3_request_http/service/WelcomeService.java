package org.spring.td_prog3_request_http.service;

import org.spring.td_prog3_request_http.model.Student;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.List;

@Service
public class WelcomeService {
    private final List<Student> students = new ArrayList<>();
    public String getWelcomeService(@RequestParam String name){
        return "Welcome "+name;
    }
}
