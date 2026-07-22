package tasks;

import java.util.Scanner;

public class Task10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int number;
        int sum=0;
        do{
            number = getInput.getInt(sc, "Введите число: ");
        if(number!=0) {
            sum += number;
        }
        }while (number!=0);

        System.out.println(sum);
        sc.close();
    }
}
