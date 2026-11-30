package org.example.lambda.hurd.Result;

public class Result {
    public static String process(String text, Transformer transformer){
        return transformer.transform(text);
    }

    public static void main(String[] args) {
       String result = Result.process("Вася ", loh -> loh.toUpperCase());
        System.out.println(result);

        String result2 = Result.process("Вася ", name -> name + "!!!");
        System.out.println(result2);

        String result3 = Result.process("Айа йаа й ", item -> item.replace(" ", "_"));
        System.out.println(result3);

        System.out.println(
        Result.process("Вася ", String::toUpperCase) +
        Result.process("Вася ", name -> name + "!!!") +
        Result.process("Айа йаа й ", item -> item.replace(" ", "_"))
        );

        String result4 = Result.process("Вася ", loh -> loh.toUpperCase());

        String result5 = Result.process(result4, name -> name + "!!!");

        String result6 = Result.process(result5, item -> item.replace(" ", "_"));
        System.out.println(result6);
    }
    }

