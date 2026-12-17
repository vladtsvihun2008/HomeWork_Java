package semester1.practice02.homework;

import java.util.Scanner;

public class Task4SmartHomeClimate {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Поточна температура (°C): ");
        double currentTemp = scanner.nextDouble();
        System.out.print("Бажана температура (°C): ");
        double desiredTemp = scanner.nextDouble();
        System.out.print("Вологість (%): ");
        int humidity = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Сезон (зима/літо/міжсезоння): ");
        String season = scanner.nextLine().trim();
        System.out.print("Режим (1-Standby, 2-Eco, 3-Party, 4-Night, 5-Vacation): ");
        int mode = scanner.nextInt();
        System.out.print("Вікна відчинені? (true/false): ");
        boolean windowsOpen = scanner.nextBoolean();

        boolean blocked = windowsOpen && mode != 5;
        if (blocked) {
            System.out.println("Увага: вікна відчинені, обігрів та охолодження заблоковано.");
        }

        double targetTemp = desiredTemp;
        String modeName;
        switch (mode) {
            case 1:
                modeName = "Standby";
                break;
            case 2:
                modeName = "Eco";
                if (season.equalsIgnoreCase("зима")) {
                    targetTemp = desiredTemp - 2.0;
                } else if (season.equalsIgnoreCase("літо")) {
                    targetTemp = desiredTemp + 2.0;
                }
                break;
            case 3:
                modeName = "Party";
                targetTemp = desiredTemp - 1.5;
                break;
            case 4:
                modeName = "Night";
                targetTemp = 19.0;
                break;
            case 5:
                modeName = "Vacation";
                targetTemp = season.equalsIgnoreCase("зима") ? 12.0 : 28.0;
                break;
            default:
                modeName = "Невідомий";
                break;
        }

        String thermoState;
        if (blocked) {
            thermoState = "Вимкнено (відчинені вікна)";
        } else if (currentTemp - targetTemp > 0.5) {
            thermoState = "Кондиціонер увімкнено (охолодження)";
        } else if (targetTemp - currentTemp > 0.5) {
            thermoState = "Опалення увімкнено (обігрів)";
        } else {
            thermoState = "Температура в нормі (очікування)";
        }

        String humidityState = "Вологість оптимальна";
        if (humidity < 40) {
            humidityState = "Зволожувач увімкнено (вологість " + humidity + "%)";
        } else if (humidity > 65) {
            humidityState = "Осушувач увімкнено (вологість " + humidity + "%)";
        }

        String energyMode = blocked ? "Зупинено" : ((mode == 2 || mode == 4 || mode == 5) ? "Оптимізоване" : "Звичайне");

        System.out.println();
        System.out.println("Режим: " + modeName);
        System.out.printf("Цільова температура: %.2f°C%n", targetTemp);
        System.out.printf("Поточна температура: %.2f°C%n", currentTemp);
        System.out.println("Терморегуляція: " + thermoState);
        System.out.println("Мікроклімат: " + humidityState);
        System.out.println("Енергоспоживання: " + energyMode);

        scanner.close();
    }
}
