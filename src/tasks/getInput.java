package tasks;

import java.util.Scanner;

public class getInput {
    public static int getInt(Scanner sc, String text){
        while (true){
            System.out.print(text);
            if(sc.hasNextInt()){
                return sc.nextInt();
            }else{
                System.out.println("Ошибка");
                sc.next();

            }

        }
    }

}
