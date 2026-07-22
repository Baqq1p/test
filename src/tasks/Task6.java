package tasks;

import java.util.Scanner;

public class Task6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int age = getInput.getInt(sc, "Введите возраст: ");

        System.out.println(age>=18 ? "можно":"нельзя");
        sc.close();
    }
}
