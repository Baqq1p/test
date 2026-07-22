package tasks;

import java.util.Scanner;

public class Task13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Введите пример: ");
        String input = sc.nextLine();


        String[] parts = input.split(" ");
        if(parts.length !=3){
            return;
        }

        System.out.println("Первая часть: " + parts[0]);
        System.out.println("Вторая часть: " + parts[1]);
        System.out.println("Третья часть: " + parts[2]);

        sc.close();
    }
}
