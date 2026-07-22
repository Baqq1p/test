package tasks.task16;

import java.util.Scanner;

public class Task16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Введите выражение: ");
        String input = sc.nextLine();

        int result = Calc.solve(input);
        System.out.println(result);

        sc.close();
    }
}
