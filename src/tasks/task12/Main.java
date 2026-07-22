package tasks.task12;

import tasks.getInput;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = getInput.getInt(sc, "Введите число: ");

        System.out.println(Test.isEven(a));
    }
}
