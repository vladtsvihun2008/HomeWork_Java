package semester1.practice06.homework;

import java.util.Locale;

class Vector2D {
    private double x;
    private double y;

    public void set(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double getLength() {
        return Math.sqrt(x * x + y * y);
    }

    public double dotProduct(Vector2D other) {
        return x * other.x + y * other.y;
    }

    public boolean isPerpendicularTo(Vector2D other) {
        return Math.abs(dotProduct(other)) < 1e-9;
    }

    public void normalize() {
        double len = getLength();
        if (len > 0) {
            x /= len;
            y /= len;
        }
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "(%.2f; %.2f)", x, y);
    }
}

public class Task3Vector2D {
    public static void main(String[] args) {
        Vector2D a = new Vector2D();
        a.set(3, 4);

        Vector2D b = new Vector2D();
        b.set(-4, 3);

        System.out.printf(Locale.US, "Вектор A: %s, довжина = %.2f%n", a, a.getLength());
        System.out.printf(Locale.US, "Вектор B: %s, довжина = %.2f%n%n", b, b.getLength());

        System.out.printf(Locale.US, "Скалярний добуток A * B = %.2f%n", a.dotProduct(b));
        System.out.println("Перпендикулярні: " + (a.isPerpendicularTo(b) ? "так" : "ні"));

        a.normalize();
        System.out.printf(Locale.US, "%nПісля нормалізації A: %s, довжина = %.2f%n", a, a.getLength());
    }
}
