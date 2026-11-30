package org.example.StreamApi;

import java.util.List;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<Person> people = Data.getPersons();

        people.stream()
                .filter(p -> p.getFirstname().equals("Игорь"))
                .toList().forEach(person -> System.out.println(person));

    }



}
