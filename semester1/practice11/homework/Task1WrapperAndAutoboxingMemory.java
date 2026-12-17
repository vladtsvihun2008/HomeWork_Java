package semester1.practice11.homework;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Task1WrapperAndAutoboxingMemory {
    public static void main(String[] args) {
        inspectIntegerCache(new int[]{-128, -50, 0, 127, 128, 500, 2026});
        demonstrateAutoboxing();

        String[] packets = {"  145 ", "-30", "ERR_404", "980", "", null, "2147483647", "-85"};
        printExtremesAndStats(parseTelemetryStream(packets));
    }

    public static void inspectIntegerCache(int[] testValues) {
        System.out.println("Кеш Integer (-128..127):");
        System.out.println("Число | == | equals");
        for (int value : testValues) {
            Integer first = Integer.valueOf(value);
            Integer second = Integer.valueOf(value);
            System.out.println(value + " | " + (first == second) + " | " + first.equals(second));
        }
        System.out.println();
    }

    public static void demonstrateAutoboxing() {
        Integer boxedInt = 42;
        int unboxedInt = boxedInt;
        Double boxedDouble = 3.5;
        double unboxedDouble = boxedDouble;
        Boolean boxedBool = true;
        boolean unboxedBool = boxedBool;
        System.out.println("Автопакування: " + unboxedInt + ", " + unboxedDouble + ", " + unboxedBool);

        List<Integer> numbers = Arrays.asList(45, null, -12, 88, null, 102);
        int sum = 0;
        for (Integer value : numbers) {
            if (value != null) {
                sum += value;
            }
        }
        System.out.println("Сума без null: " + sum + "\n");
    }

    public static List<Integer> parseTelemetryStream(String[] rawPackets) {
        List<Integer> result = new ArrayList<>();
        for (String packet : rawPackets) {
            if (packet == null || packet.trim().isEmpty()) {
                continue;
            }
            try {
                result.add(Integer.parseInt(packet.trim()));
            } catch (NumberFormatException e) {
                System.out.println("Пропущено некоректний пакет: " + packet);
            }
        }
        return result;
    }

    public static void printExtremesAndStats(List<Integer> validData) {
        if (validData.isEmpty()) {
            System.out.println("Немає чисел");
            return;
        }
        int min = validData.get(0);
        int max = validData.get(0);
        long sum = 0;
        for (int value : validData) {
            if (value < min) min = value;
            if (value > max) max = value;
            sum += value;
        }
        System.out.println("Дані: " + validData);
        System.out.println("Мінімум: " + min + ", максимум: " + max + ", сума: " + sum);

        validData.remove(Integer.valueOf(-30));
        System.out.println("Після видалення значення -30: " + validData);
        validData.remove(0);
        System.out.println("Після видалення індексу 0: " + validData);
    }
}
