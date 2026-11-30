package org.example.StreamApi;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;

@Data
@AllArgsConstructor
public class Person {
    private String firstname;
    private String lastname;
    private int age;
}
