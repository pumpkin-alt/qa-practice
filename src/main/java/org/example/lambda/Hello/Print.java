package org.example.lambda.Hello;

public class Print {
    public static void print(Greeting greeting){
        greeting.seyHello();
    }


    public static void main(String[] args) {

        Greeting greeting = () -> System.out.println("Привет мир!");
        Print.print(greeting);

    }
}