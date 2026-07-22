package tasks;

import java.util.Scanner;

public class Task5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = getInput.getInt(sc, "Введите число: ");
        if(a%2==0){
            System.out.println("четное");
        }else{
            System.out.println("нечетное");
        }
        sc.close();
    }
}
