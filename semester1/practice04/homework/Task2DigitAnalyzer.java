package semester1.practice04.homework;

import java.util.Scanner;

public class Task2DigitAnalyzer {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введіть додатне ціле число: ");
        int number = scanner.nextInt();

        int x = number;
        int count = 0;
        int sum = 0;
        int maxDigit = 0;
        int reversed = 0;

        if (x == 0) {
            count = 1;
        }
        while (x > 0) {
            int digit = x % 10;
            count++;
            sum += digit;
            if (digit > maxDigit) {
                maxDigit = digit;
            }
            reversed = reversed * 10 + digit;
            x /= 10;
        }

        System.out.println();
        System.out.println("Число: " + number);
        System.out.println("Кількість цифр: " + count);
        System.out.println("Сума цифр: " + sum);
        System.out.println("Найбільша цифра: " + maxDigit);
        System.out.println("Перевернуте число: " + reversed);
        System.out.println(number == reversed ? "Число є паліндромом." : "Число не є паліндромом.");

        scanner.close();
    }
}
