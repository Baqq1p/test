package tasks;

import java.util.Scanner;

public class Task9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String text;
        while (true){
            System.out.println("привет");
            text = sc.nextLine();
            if(text.equalsIgnoreCase("stop")){
               break;
            }
        }
        sc.close();
    }

}
