package semester1.practice02.homework;

import java.util.Scanner;

public class Task1FuelCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Відстань (км): ");
        double distance = scanner.nextDouble();
        System.out.print("Витрата на 100 км (л): ");
        double consumption = scanner.nextDouble();
        System.out.print("Тип пального (1 - А-95, 2 - Дизель, 3 - Газ): ");
        int type = scanner.nextInt();

        if (distance <= 0 || consumption <= 0) {
            System.out.println("Помилка: відстань і витрата мають бути більшими за 0.");
            scanner.close();
            return;
        }

        double price;
        String fuelName;
        switch (type) {
            case 1:
                price = 56.50;
                fuelName = "Бензин А-95";
                break;
            case 2:
                price = 52.80;
                fuelName = "Дизель";
                break;
            case 3:
                price = 29.40;
                fuelName = "Газ";
                break;
            default:
                System.out.println("Помилка: невідомий тип пального.");
                scanner.close();
                return;
        }

        double liters = distance * consumption / 100.0;
        double baseCost = liters * price;
        double discount = baseCost >= 2000.0 ? baseCost * 0.05 : 0.0;
        double total = baseCost - discount;

        System.out.println();
        System.out.printf("Пальне: %s (%.2f грн/л)%n", fuelName, price);
        System.out.printf("Потрібно пального: %.2f л%n", liters);
        System.out.printf("Базова вартість: %.2f грн%n", baseCost);
        System.out.printf("Знижка (5%%): %.2f грн%n", discount);
        System.out.printf("До сплати: %.2f грн%n", total);

        scanner.close();
    }
}
