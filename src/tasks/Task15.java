package tasks;

public class Task15 {
    public static void main(String[] args) {

        try {
            int number = Integer.parseInt("ф");
            number += 1;
            System.out.println(number);
        }catch (NumberFormatException e){
            System.out.println("Надо ввести число");
        }
    }
}
