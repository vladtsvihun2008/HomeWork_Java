package semester1.practice04.homework;

import java.util.Locale;
import java.util.Scanner;

public class Task1RangeStatistics {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n;
        do {
            System.out.print("Введіть число N (> 0): ");
            n = scanner.nextInt();
            if (n <= 0) {
                System.out.println("Помилка: N має бути більшим за 0.");
            }
        } while (n <= 0);

        int sum = 0;
        int sumEven = 0;
        int sumOdd = 0;
        int evenCount = 0;
        int oddCount = 0;

        for (int i = 1; i <= n; i++) {
            sum += i;
            if (i % 2 == 0) {
                sumEven += i;
                evenCount++;
            } else {
                sumOdd += i;
                oddCount++;
            }
        }

        double average = (double) sum / n;

        System.out.println();
        System.out.println("Діапазон [1 .. " + n + "]:");
        System.out.println("Загальна сума: " + sum);
        System.out.println("Парні: сума = " + sumEven + ", кількість = " + evenCount);
        System.out.println("Непарні: сума = " + sumOdd + ", кількість = " + oddCount);
        System.out.printf(Locale.US, "Середнє арифметичне: %.2f%n", average);

        scanner.close();
    }
}
