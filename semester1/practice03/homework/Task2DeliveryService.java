package semester1.practice03.homework;

import java.util.Locale;
import java.util.Scanner;

public class Task2DeliveryService {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in).useLocale(Locale.US);

        System.out.print("Вага відправлення (кг): ");
        double weight = sc.nextDouble();
        System.out.print("Відстань транспортування (км): ");
        int distance = sc.nextInt();
        System.out.print("Пункт призначення (1 - Відділення, 2 - Поштомат, 3 - Кур'єр): ");
        int deliveryType = sc.nextInt();
        sc.nextLine();
        System.out.print("Чи є у вас карта Premium? (так/ні): ");
        String premiumInput = sc.nextLine().trim();

        if (weight <= 0 || weight > 50.0) {
            System.out.println("Помилка: вага має бути від 0 до 50.0 кг.");
            sc.close();
            return;
        }
        if (distance <= 0) {
            System.out.println("Помилка: відстань має бути більшою за 0 км.");
            sc.close();
            return;
        }

        double baseTariff;
        String deliveryName;
        switch (deliveryType) {
            case 1 -> {
                baseTariff = 50.0;
                deliveryName = "Відділення";
            }
            case 2 -> {
                if (weight > 15.0) {
                    System.out.println("Поштомат не підтримує вантажі понад 15 кг.");
                    sc.close();
                    return;
                }
                baseTariff = 60.0;
                deliveryName = "Поштомат";
            }
            case 3 -> {
                baseTariff = 100.0;
                deliveryName = "Кур'єр";
            }
            default -> {
                System.out.println("Помилка: некоректний тип доставки.");
                sc.close();
                return;
            }
        }

        double distanceFee = 0.0;
        if (distance > 200) {
            distanceFee = 80.0;
        } else if (distance > 50) {
            distanceFee = 35.0;
        }

        boolean isPremium = premiumInput.equalsIgnoreCase("так");
        double subtotal = baseTariff + distanceFee;
        double finalCost = isPremium ? subtotal * 0.8 : subtotal;

        System.out.println();
        System.out.printf(Locale.US, "Тип доставки: %s (базовий тариф: %.2f грн)%n", deliveryName, baseTariff);
        System.out.printf(Locale.US, "Доплата за відстань (%d км): %.2f грн%n", distance, distanceFee);
        System.out.printf(Locale.US, "Сума до знижки: %.2f грн%n", subtotal);
        System.out.println("Статус клієнта: " + (isPremium ? "Premium (-20%)" : "Звичайний"));
        System.out.printf(Locale.US, "Разом до сплати: %.2f грн%n", finalCost);

        sc.close();
    }
}
