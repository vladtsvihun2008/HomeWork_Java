package semester1.practice03.homework;

import java.util.Locale;
import java.util.Scanner;

public class Task1FuelCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in).useLocale(Locale.US);

        System.out.print("Відстань поїздки (км): ");
        double distance = sc.nextDouble();
        System.out.print("Середня витрата на 100 км (л): ");
        double consumption = sc.nextDouble();
        System.out.print("Тип пального (1 - А-95, 2 - Дизель, 3 - Газ): ");
        int fuelType = sc.nextInt();

        if (distance <= 0 || consumption <= 0) {
            System.out.println("Помилка: відстань та витрата мають бути більшими за 0.");
            sc.close();
            return;
        }

        String fuelName;
        double price;
        switch (fuelType) {
            case 1 -> {
                fuelName = "Бензин А-95";
                price = 56.50;
            }
            case 2 -> {
                fuelName = "Дизель";
                price = 52.80;
            }
            case 3 -> {
                fuelName = "Газ";
                price = 29.40;
            }
            default -> {
                System.out.println("Помилка: невідомий тип пального.");
                sc.close();
                return;
            }
        }

        double liters = distance * consumption / 100.0;
        double baseCost = liters * price;
        double discount = baseCost >= 2000.0 ? baseCost * 0.05 : 0.0;
        double finalCost = baseCost - discount;

        System.out.println();
        System.out.printf(Locale.US, "Пальне: %s (%.2f грн/л)%n", fuelName, price);
        System.out.printf(Locale.US, "Витрачено пального: %.2f л%n", liters);
        System.out.printf(Locale.US, "Базова вартість: %.2f грн%n", baseCost);
        System.out.printf(Locale.US, "Знижка АЗС (5%%): %.2f грн%n", discount);
        System.out.printf(Locale.US, "До сплати: %.2f грн%n", finalCost);

        sc.close();
    }
}
