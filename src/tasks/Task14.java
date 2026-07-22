package tasks;

import java.util.Scanner;

public class Task14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Введите строку: ");
        String input = sc.nextLine();
        System.out.println(input.length());
        System.out.println(input.trim().length());
        sc.close();
    }
}
