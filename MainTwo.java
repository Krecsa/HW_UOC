import java.util.Scanner;

public class MainTwo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

    int win = 0;

        while (true) {
            System.out.println("Введите год:");
            int year = scanner.nextInt();
            System.out.println("Введите количество дней в этом году:");
            int days = scanner.nextInt();

            boolean leapYear = (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);

            if ((leapYear && days == 366) || (leapYear && days != 365)) {
                win++;

            } else {
                System.out.println("Неправильно! Ваш счёт: " + win);
                break;
        }
        }
    }
}
