package semester1.practice04.homework;

import java.util.Locale;
import java.util.Scanner;

public class Task4PrimeFinder {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n;
        do {
            System.out.print("Введіть верхню межу N (>= 2): ");
            n = scanner.nextInt();
            if (n < 2) {
                System.out.println("Помилка: N має бути не меншим за 2.");
            }
        } while (n < 2);

        System.out.println("\nПрості числа від 2 до " + n + ":");
        int count = 0;
        int sum = 0;

        for (int num = 2; num <= n; num++) {
            boolean isPrime = true;
            for (int d = 2; d * d <= num; d++) {
                if (num % d == 0) {
                    isPrime = false;
                    break;
                }
            }
            if (isPrime) {
                if (count > 0) {
                    System.out.print(", ");
                }
                System.out.print(num);
                count++;
                sum += num;
            }
        }

        double percent = (double) count / (n - 1) * 100.0;
        System.out.println("\n");
        System.out.println("Усього чисел у діапазоні: " + (n - 1));
        System.out.println("Простих чисел: " + count);
        System.out.println("Сума простих чисел: " + sum);
        System.out.printf(Locale.US, "Частка простих чисел: %.2f%%%n", percent);

        scanner.close();
    }
}
