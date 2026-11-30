package org.example.lambda.hurd.Array;


public class Array {

    public static void printIf(int[] array, Condition condition) {
        for (int num : array) {
            if (condition.check(num)) {
                System.out.print(num + " ");
            }
        }
        System.out.println();
    }

    public static void main(String[] args) {

        int[] array = new int[]{1, 2, 3, 4, 5, 6};

//        Condition condition = (a) -> a % 2 == 0;
//        Array.printIf(array, condition);
        Array.printIf(array, (a)-> a%2==0);
        Array.printIf(array, (a)-> a%3==0);
//        Array.printIf(array, int::2% 2 == 0);

        Condition condition1 = (a) -> a > 3;
        Array.printIf(array, condition1);
    }
}
