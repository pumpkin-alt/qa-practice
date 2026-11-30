package org.example;

import java.util.Optional;

public class OptionalPractice {
    public static void main(String[] args) {

        String emptyString = null;
        System.out.println(
        Optional.ofNullable(emptyString).orElse("Пустое значение")
        );

        String nonEmptyString = "QA";
        System.out.println(
                Optional.ofNullable(nonEmptyString).orElse("Пустое значение")
        );
    }
}
