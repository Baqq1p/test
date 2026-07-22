package tasks;

import java.util.Scanner;

public class Task7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int score = getInput.getInt(sc, "Введите баллы: ");
        if(score<0||score>100){
            System.out.println("не бывает");
        }
        else if(score>= 90){
            System.out.println("оценка: A");
        }else if(score>=70){
            System.out.println("оценка: B");

        }else{
            System.out.println("оценка: C");
        }
        sc.close();
    }
}
