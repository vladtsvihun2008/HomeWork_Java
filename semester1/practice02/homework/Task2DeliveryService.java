package semester1.practice02.homework;

import java.util.Scanner;

public class Task2DeliveryService {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Вага відправлення (кг): ");
        double weight = scanner.nextDouble();
        System.out.print("Відстань (км): ");
        int distance = scanner.nextInt();
        System.out.print("Доставка (1 - Відділення, 2 - Поштомат, 3 - Кур'єр): ");
        int type = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Є карта Premium? (так/ні): ");
        String premiumAnswer = scanner.nextLine().trim();

        if (weight <= 0 || weight > 50.0) {
            System.out.println("Помилка: вага має бути від 0 до 50 кг.");
            scanner.close();
            return;
        }
        if (distance <= 0) {
            System.out.println("Помилка: відстань має бути більшою за 0.");
            scanner.close();
            return;
        }

        double baseTariff;
        String deliveryName;
        switch (type) {
            case 1:
                baseTariff = 50.0;
                deliveryName = "Відділення";
                break;
            case 2:
                if (weight > 15.0) {
                    System.out.println("Поштомат не приймає посилки понад 15 кг.");
                    scanner.close();
                    return;
                }
                baseTariff = 60.0;
                deliveryName = "Поштомат";
                break;
            case 3:
                baseTariff = 100.0;
                deliveryName = "Кур'єр";
                break;
            default:
                System.out.println("Помилка: невідомий тип доставки.");
                scanner.close();
                return;
        }

        double distanceFee = 0.0;
        if (distance > 200) {
            distanceFee = 80.0;
        } else if (distance > 50) {
            distanceFee = 35.0;
        }

        boolean isPremium = premiumAnswer.equalsIgnoreCase("так");
        double subtotal = baseTariff + distanceFee;
        double total = isPremium ? subtotal * 0.8 : subtotal;

        System.out.println();
        System.out.printf("Доставка: %s (%.2f грн)%n", deliveryName, baseTariff);
        System.out.printf("Доплата за відстань (%d км): %.2f грн%n", distance, distanceFee);
        System.out.printf("Сума до знижки: %.2f грн%n", subtotal);
        System.out.println("Статус: " + (isPremium ? "Premium (-20%)" : "Звичайний"));
        System.out.printf("Разом до сплати: %.2f грн%n", total);

        scanner.close();
    }
}
