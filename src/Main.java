//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        // Задача 1
        for (int i = 1; i <= 10; i++) {
            System.out.println(i);
        }

        // Задача 2
        for (int i = 10; i > 0; i--) {
            System.out.println(i);
        }

        // Задача 3
        for (int i = 0; i < 17; i += 2) {
            System.out.println(i);
        }

        // Задача 4
        for (int i = 10; i >= -10; i--) {
            System.out.println(i);
        }

        // Задача 5
        for (int i = 1904; i < 2096; i += 4) {
            if ((i % 400 == 0) || (i % 100 != 0)) {
                System.out.println(i + " год является високосным");
            }
        }

        // Задача 6
        for (int i = 7; i <= 98; i += 7) {
            System.out.println(i);
        }

        // Задача 7
        for (int i = 1; i <= 512; i *= 2) {
            System.out.println(i);
        }

        // Задача 8
        int monthlyDeposit = 29000;
        int totalSavings = 0;
        for (int i = 1; i <= 12; i++) {
            totalSavings = totalSavings + monthlyDeposit;
            System.out.println("Месяц " + i + ", сумма накоплений равна " + totalSavings + " рублей");
        }

        // Задача 9
        int deposit = 29000;
        int total = 0;
        for (int i = 1; i <= 12; i++) {
            total = total + total / 100;
            total = total + deposit;
            System.out.println("Месяц " + i + ", сумма накоплений равна " + total + " рублей");
        }

        // Задача 10
        for (int i = 1; i <= 10; i++) {
            System.out.println("2*" + i + "=" + 2 * i);
        }
    }
}