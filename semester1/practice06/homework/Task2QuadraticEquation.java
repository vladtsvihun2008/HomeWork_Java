package semester1.practice06.homework;

import java.util.Locale;

class QuadraticEquation {
    private double a;
    private double b;
    private double c;

    public void setCoefficients(double a, double b, double c) {
        if (a == 0) {
            System.out.println("Увага: коефіцієнт 'a' не може бути 0, замінено на 1.0.");
            a = 1.0;
        }
        this.a = a;
        this.b = b;
        this.c = c;
    }

    public double getDiscriminant() {
        return b * b - 4 * a * c;
    }

    public void printSolution() {
        double d = getDiscriminant();
        System.out.printf(Locale.US, "Рівняння: %.1f*x^2 + (%.1f)*x + %.1f = 0%n", a, b, c);
        System.out.printf(Locale.US, "D = %.2f%n", d);
        if (d > 0) {
            double x1 = (-b + Math.sqrt(d)) / (2 * a);
            double x2 = (-b - Math.sqrt(d)) / (2 * a);
            System.out.printf(Locale.US, "Два корені: x1 = %.2f, x2 = %.2f%n", x1, x2);
        } else if (d == 0) {
            System.out.printf(Locale.US, "Один корінь: x = %.2f%n", -b / (2 * a));
        } else {
            System.out.println("Дійсних коренів немає.");
        }
    }
}

public class Task2QuadraticEquation {
    public static void main(String[] args) {
        QuadraticEquation eq = new QuadraticEquation();

        eq.setCoefficients(1, -5, 6);
        eq.printSolution();
        System.out.println();

        eq.setCoefficients(1, -4, 4);
        eq.printSolution();
        System.out.println();

        eq.setCoefficients(1, 2, 5);
        eq.printSolution();
    }
}
