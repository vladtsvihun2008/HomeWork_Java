package semester1.practice04.homework;

import java.util.Locale;
import java.util.Scanner;

public class Task3FibonacciSeries {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n;
        do {
            System.out.print("Скільки чисел Фібоначчі згенерувати (N >= 3): ");
            n = scanner.nextInt();
            if (n < 3) {
                System.out.println("Помилка: N має бути не меншим за 3.");
            }
        } while (n < 3);

        int f1 = 1;
        int f2 = 1;
        System.out.println("\n1: " + f1);
        System.out.println("2: " + f2);

        double ratio = 1.0;
        for (int i = 3; i <= n; i++) {
            int next = f1 + f2;
            ratio = (double) next / f2;
            System.out.printf(Locale.US, "%d: %d (F(n)/F(n-1) = %.6f)%n", i, next, ratio);
            f1 = f2;
            f2 = next;
        }

        System.out.printf(Locale.US, "%nНаближення золотого перетину: %.6f (еталон 1.618034)%n", ratio);

        scanner.close();
    }
}
