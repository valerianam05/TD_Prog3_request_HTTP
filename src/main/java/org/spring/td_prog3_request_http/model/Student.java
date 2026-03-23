package org.spring.td_prog3_request_http.model;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@lombok.Data
@AllArgsConstructor
@NoArgsConstructor

public class Student {
        private String reference;
        private String name;
        private String lastName;
        private Integer age;
    }
