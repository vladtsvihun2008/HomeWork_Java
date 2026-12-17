package semester1.practice02.homework;

import java.util.Scanner;

public class Task3CreditScoring {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Вік позичальника: ");
        int age = scanner.nextInt();
        System.out.print("Місячний дохід (грн): ");
        double income = scanner.nextDouble();
        System.out.print("Негативна кредитна історія (true/false): ");
        boolean badHistory = scanner.nextBoolean();
        System.out.print("Сума кредиту (грн): ");
        double amount = scanner.nextDouble();
        System.out.print("Термін (місяців): ");
        int months = scanner.nextInt();

        boolean ageOk = age >= 21 && age <= 65;
        boolean historyOk = !badHistory;
        boolean paymentOk = months > 0 && (amount / months) <= (income * 0.5);
        double rate = income >= 35000.0 ? 14.5 : 21.0;

        System.out.println();
        if (ageOk && historyOk && paymentOk) {
            double monthly = amount / months;
            double share = monthly / income * 100.0;
            System.out.println("Статус: СХВАЛЕНО");
            System.out.printf("Платіж на місяць: %.2f грн (%.1f%% від доходу)%n", monthly, share);
            System.out.printf("Ставка: %.1f%% річних%n", rate);
            System.out.printf("Допустимий платіж: %.2f грн/міс%n", income * 0.5);
        } else {
            System.out.println("Статус: ВІДХИЛЕНО");
            if (!ageOk) {
                System.out.println("Причина: вік має бути від 21 до 65 років.");
            } else if (!historyOk) {
                System.out.println("Причина: негативна кредитна історія.");
            } else if (months <= 0) {
                System.out.println("Причина: некоректний термін кредиту.");
            } else {
                System.out.println("Причина: щомісячний платіж перевищує 50% доходу.");
            }
        }

        scanner.close();
    }
}
