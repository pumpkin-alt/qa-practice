package org.example.lambda.Calculate;

public class Calculate {

    public static int calculate(int a, int b, Operator op) {
        return op.operate(a, b);
    }

    public static void main(String[] args) {

        Operator operator = ((a, b) -> a + b);
        int resultSum = Calculate.calculate(5, 10, operator);

        Operator operator1 = ((a, b) -> a * b);
       int resultOp = Calculate.calculate(10, 2, operator1);

        System.out.println("Произведение - " + resultOp + "\nСумма - " + resultSum);

    }
}
