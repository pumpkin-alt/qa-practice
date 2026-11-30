package org.example.lambda.hurd;

public class Math {
    public static int math(int a, int b, MathAction mathAction) {
        return mathAction.apply(a, b);
    }
    public static void main(String[] args) {
//    Math.math((a, b) -> );
    }
}