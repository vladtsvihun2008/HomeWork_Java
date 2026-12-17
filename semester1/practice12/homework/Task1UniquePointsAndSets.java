package semester1.practice12.homework;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;

class Point2D {
    private final int x;
    private final int y;

    public Point2D(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public double distanceFromOrigin() {
        return Math.hypot(x, y);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Point2D point)) return false;
        return x == point.x && y == point.y;
    }

    @Override
    public int hashCode() { return Objects.hash(x, y); }

    @Override
    public String toString() { return "(" + x + "; " + y + ")"; }
}

public class Task1UniquePointsAndSets {
    private static Set<Point2D> union(Set<Point2D> a, Set<Point2D> b) {
        Set<Point2D> result = new HashSet<>(a);
        result.addAll(b);
        return result;
    }

    private static Set<Point2D> intersection(Set<Point2D> a, Set<Point2D> b) {
        Set<Point2D> result = new HashSet<>(a);
        result.retainAll(b);
        return result;
    }

    private static Set<Point2D> difference(Set<Point2D> a, Set<Point2D> b) {
        Set<Point2D> result = new HashSet<>(a);
        result.removeAll(b);
        return result;
    }

    private static int removeFarPoints(Set<Point2D> points, double maxRadius) {
        Iterator<Point2D> it = points.iterator();
        int removed = 0;
        while (it.hasNext()) {
            if (it.next().distanceFromOrigin() > maxRadius) {
                it.remove();
                removed++;
            }
        }
        return removed;
    }

    public static void main(String[] args) {
        ArrayList<Point2D> sensorA = new ArrayList<>(Arrays.asList(
                new Point2D(0, 0), new Point2D(3, 4), new Point2D(1, 2),
                new Point2D(3, 4), new Point2D(6, 8), new Point2D(5, 0), new Point2D(1, 2)));
        ArrayList<Point2D> sensorB = new ArrayList<>(Arrays.asList(
                new Point2D(3, 4), new Point2D(5, 0), new Point2D(2, 2),
                new Point2D(8, 6), new Point2D(2, 2), new Point2D(0, 10)));

        Set<Point2D> setA = new HashSet<>(sensorA);
        Set<Point2D> setB = new HashSet<>(sensorB);
        System.out.println("Сенсор A (" + sensorA.size() + " -> унікальних " + setA.size() + "): " + setA);
        System.out.println("Сенсор B (" + sensorB.size() + " -> унікальних " + setB.size() + "): " + setB);

        Set<Point2D> union = union(setA, setB);
        Set<Point2D> intersection = intersection(setA, setB);
        Set<Point2D> difference = difference(setA, setB);
        System.out.println("Об'єднання [" + union.size() + "]: " + union);
        System.out.println("Перетин [" + intersection.size() + "]: " + intersection);
        System.out.println("Різниця A - B [" + difference.size() + "]: " + difference);

        assert setA.size() == 5 && setB.size() == 5;
        assert union.size() == 8 && intersection.size() == 2 && difference.size() == 3;

        int removed = removeFarPoints(union, 7.0);
        System.out.println("Видалено поза радіусом 7.0: " + removed);
        System.out.println("Залишилось [" + union.size() + "]: " + union);
        assert removed == 3 && union.size() == 5;
    }
}
