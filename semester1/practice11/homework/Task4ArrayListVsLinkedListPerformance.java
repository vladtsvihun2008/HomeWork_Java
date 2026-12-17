package semester1.practice11.homework;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;

public class Task4ArrayListVsLinkedListPerformance {
    public static double measureInsertions(List<Integer> list, int count, boolean middle) {
        long start = System.nanoTime();
        for (int i = 0; i < count; i++) {
            int index = middle ? list.size() / 2 : 0;
            list.add(index, i);
        }
        return (System.nanoTime() - start) / 1_000_000.0;
    }

    public static void main(String[] args) {
        List<Integer> arrayList = new ArrayList<>();
        List<Integer> linkedList = new LinkedList<>();
        int count = 20000;

        for (boolean middle : new boolean[]{false, true}) {
            arrayList.clear();
            linkedList.clear();
            double arrayTime = measureInsertions(arrayList, count, middle);
            double linkedTime = measureInsertions(linkedList, count, middle);

            System.out.println(middle ? "Вставка в середину:" : "Вставка на початок:");
            System.out.printf(Locale.US, "  ArrayList:  %.2f мс%n", arrayTime);
            System.out.printf(Locale.US, "  LinkedList: %.2f мс%n", linkedTime);
            System.out.println("  Швидший: " + (arrayTime < linkedTime ? "ArrayList" : "LinkedList") + "\n");
        }

        List<Integer> numbers = new ArrayList<>(Arrays.asList(45, 12, 89, 3, 22, 67));
        System.out.println("До сортування: " + numbers);
        Collections.sort(numbers);
        System.out.println("Після сортування: " + numbers);
        List<Integer> sub = numbers.subList(1, 4);
        System.out.println("Підсписок: " + sub);
        sub.set(0, 999);
        System.out.println("Після зміни підсписку: " + numbers);
    }
}
