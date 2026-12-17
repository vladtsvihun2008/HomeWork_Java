package semester1.practice03.homework;

import java.util.Locale;
import java.util.Scanner;

public class Task4SmartHomeClimate {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in).useLocale(Locale.US);

        System.out.print("Поточна температура (°C): ");
        double currentTemp = sc.nextDouble();
        System.out.print("Бажана температура (°C): ");
        double desiredTemp = sc.nextDouble();
        System.out.print("Вологість повітря (%): ");
        int humidity = sc.nextInt();
        sc.nextLine();
        System.out.print("Сезон (зима/літо/міжсезоння): ");
        String season = sc.nextLine().trim();
        System.out.print("Режим будинку (1-Standby, 2-Eco, 3-Party, 4-Night, 5-Vacation): ");
        int mode = sc.nextInt();
        System.out.print("Чи відчинені вікна? (true/false): ");
        boolean isWindowOpen = sc.nextBoolean();

        boolean blocked = isWindowOpen && mode != 5;
        if (blocked) {
            System.out.println("\nУвага: вікна відчинені, обігрів та кондиціонування заблоковано.");
        }

        double targetTemp = desiredTemp;
        String modeName;
        switch (mode) {
            case 1 -> modeName = "Standby (Звичайний)";
            case 2 -> {
                modeName = "Eco (Енергозбереження)";
                if (season.equalsIgnoreCase("зима")) {
                    targetTemp = desiredTemp - 2.0;
                } else if (season.equalsIgnoreCase("літо")) {
                    targetTemp = desiredTemp + 2.0;
                }
            }
            case 3 -> {
                modeName = "Party (Гості)";
                targetTemp = desiredTemp - 1.5;
            }
            case 4 -> {
                modeName = "Night (Ніч)";
                targetTemp = 19.0;
            }
            case 5 -> {
                modeName = "Vacation (Відпустка)";
                targetTemp = season.equalsIgnoreCase("зима") ? 12.0 : 28.0;
            }
            default -> modeName = "Невідомий";
        }

        String thermoStatus;
        if (blocked) {
            thermoStatus = "Кліматичні установки заблоковано";
        } else if (currentTemp - targetTemp > 0.5) {
            thermoStatus = "Кондиціонер увімкнено (охолодження)";
        } else if (targetTemp - currentTemp > 0.5) {
            thermoStatus = "Опалення увімкнено (обігрів)";
        } else {
            thermoStatus = "Температура в зоні комфорту (очікування)";
        }

        String humidityStatus = "Вологість оптимальна";
        if (humidity < 40) {
            humidityStatus = "Зволожувач увімкнено (вологість " + humidity + "% < 40%)";
        } else if (humidity > 65) {
            humidityStatus = "Осушувач увімкнено (вологість " + humidity + "% > 65%)";
        }

        String energy = mode == 2 ? "Оптимізоване" : "Стандартне";

        System.out.println();
        System.out.println("Режим роботи: " + modeName);
        System.out.printf(Locale.US, "Цільова температура: %.2f°C (базова %.1f°C)%n", targetTemp, desiredTemp);
        System.out.printf(Locale.US, "Поточна температура: %.2f°C%n", currentTemp);
        System.out.println("Терморегуляція: " + thermoStatus);
        System.out.println("Мікроклімат: " + humidityStatus);
        System.out.println("Енергоспоживання: " + energy);

        sc.close();
    }
}
