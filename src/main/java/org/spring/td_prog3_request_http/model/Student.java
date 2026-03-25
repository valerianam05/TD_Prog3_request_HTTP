package org.spring.td_prog3_request_http.model;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode

public class Student {
    private String reference;
    private String name;
    private String lastName;
    private int age;
}
