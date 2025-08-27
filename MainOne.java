import java.util.Scanner;

public class MainOne {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите год:");
        int year = scanner.nextInt();
        if (year % 400 == 0){
            System.out.println("В этом году 366 дней");
        } else if (year % 100 == 0){
            System.out.println("В этом году 365 дней");
        } else if (year % 4 == 0){
            System.out.println("В этом году 366 дней");
        } else {
            System.out.println("В этом году 365 дней");
        }
    }
}