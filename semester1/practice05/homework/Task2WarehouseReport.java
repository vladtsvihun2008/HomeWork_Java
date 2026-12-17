package semester1.practice05.homework;

public class Task2WarehouseReport {
    public static void main(String[] args) {
        String[] items = {
            "Ноутбук",
            "Смартфон",
            "Бездротові навушники",
            "Механічна клавіатура",
            "Монітор 27"
        };
        int[] quantities = {8, 3, 25, 4, 12};
        double[] prices = {28500.0, 19200.0, 1850.0, 3100.0, 9400.0};

        double[] totalValues = new double[items.length];
        double total = 0;
        int maxIndex = 0;

        for (int i = 0; i < items.length; i++) {
            totalValues[i] = quantities[i] * prices[i];
            total += totalValues[i];
            if (totalValues[i] > totalValues[maxIndex]) {
                maxIndex = i;
            }
        }

        System.out.println("Звіт складу:");
        for (int i = 0; i < items.length; i++) {
            System.out.println((i + 1) + ". " + items[i]
                    + " | Кількість: " + quantities[i]
                    + " | Ціна: " + prices[i]
                    + " | Вартість: " + totalValues[i]);
        }

        System.out.println("\nЗагальна вартість складу: " + total + " грн");
        System.out.println("Найбільший капітал у товарі: " + items[maxIndex] + " - " + totalValues[maxIndex] + " грн");

        System.out.println("\nТовари, яких залишилось менше 5:");
        for (int i = 0; i < quantities.length; i++) {
            if (quantities[i] < 5) {
                System.out.println(items[i] + " - залишилось " + quantities[i] + " шт. Потрібно замовити!");
            }
        }
    }
}
