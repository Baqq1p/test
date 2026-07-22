package tasks.task16;

import java.util.Scanner;

public class Calc {
    public static int solve(String text){
        String[] parts = text.trim().split(" ");

        try {
            int a = Integer.parseInt(parts[0]);
            int b = Integer.parseInt(parts[2]);

            return switch (parts[1]) {
                case "+" -> a + b;
                case "-" -> a - b;
                case "*" -> a * b;
                case "/" -> a / b;
                default -> {
                    System.out.print("такого знака нет");
                    yield 0;
                }
            };
        }catch (NumberFormatException e){
            System.out.println("Ошибка, вы ввели не число!");
            return 0;
        }catch (ArithmeticException e){
            System.out.println("Деление на 0 запрещено");
            return 0;
        }


    }
}
