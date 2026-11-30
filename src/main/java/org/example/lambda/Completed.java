package org.example.lambda;

public class Completed {
    public static void main(String[] args) {
        Runnable task = () -> System.out.println("Задача выполнена");
        task.run();
    }
}
