package semester1.practice03.homework;

import java.util.Locale;
import java.util.Scanner;

public class Task3CreditScoring {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in).useLocale(Locale.US);

        System.out.print("Вік позичальника: ");
        int age = sc.nextInt();
        System.out.print("Офіційний місячний дохід (грн): ");
        double monthlyIncome = sc.nextDouble();
        System.out.print("Чи є негативна кредитна історія? (true/false): ");
        boolean hasBadHistory = sc.nextBoolean();
        System.out.print("Запитувана сума кредиту (грн): ");
        double loanAmount = sc.nextDouble();
        System.out.print("Бажаний термін (місяців): ");
        int loanMonths = sc.nextInt();

        boolean ageOk = age >= 21 && age <= 65;
        boolean historyOk = !hasBadHistory;
        boolean paymentOk = loanMonths > 0 && monthlyIncome > 0 && (loanAmount / loanMonths) <= (monthlyIncome * 0.5);
        double rate = monthlyIncome >= 35000.0 ? 14.5 : 21.0;

        System.out.println();
        if (ageOk && historyOk && paymentOk) {
            double payment = loanAmount / loanMonths;
            double percent = payment / monthlyIncome * 100.0;
            System.out.println("Статус заявки: СХВАЛЕНО");
            System.out.printf(Locale.US, "Орієнтовний платіж/міс: %.2f грн (%.1f%% від доходу)%n", payment, percent);
            System.out.printf(Locale.US, "Персональна ставка: %.1f%% річних%n", rate);
            System.out.printf(Locale.US, "Максимальний платіж: %.2f грн/міс%n", monthlyIncome * 0.5);
        } else {
            System.out.println("Статус заявки: ВІДХИЛЕНО");
            if (!ageOk) {
                System.out.println("Відмова: вік не відповідає критеріям (21-65 років).");
            } else if (hasBadHistory) {
                System.out.println("Відмова: виявлено негативну кредитну історію.");
            } else {
                System.out.println("Відмова: некоректний термін або платіж перевищує 50% доходу.");
            }
        }

        sc.close();
    }
}
