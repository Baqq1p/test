package tasks.task11;

import tasks.getInput;

import java.util.Scanner;

public class Task11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = getInput.getInt(sc, "Введите первое число: ");
        int b = getInput.getInt(sc, "Введите второе число: ");

        System.out.println(Plus.sum(a,b));

    }
}
