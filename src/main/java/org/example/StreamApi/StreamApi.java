package org.example.StreamApi;

import java.util.List;

import static java.util.stream.Collectors.toList;

public class StreamApi {
    public static void main(String[] args) {
        List<String> word = List.of("Java", "QA", "Automation", "Test");
        word.stream()
                .filter(s -> s.length() > 3)
                .forEach(s -> System.out.println(s));

        System.out.println();

        word.stream()
                .map(s -> s.toLowerCase())
                .forEach(s -> System.out.println(s));

        System.out.println();

        List<Integer> nums = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9);

        nums.stream()
                .filter(n -> !(n % 2== 0))
                .map(n -> n * n)
                .forEach(s -> System.out.println(s));

        System.out.println();

        List<String> logs = List.of("ERROR: 500", "INFO: OK", "ERROR: Timeout", "DEBUG: test");

System.out.println(

        logs.stream()
                .filter(l -> l.startsWith("ERROR"))
                .count()
        );
    }
}
