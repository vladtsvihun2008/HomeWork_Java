package semester1.practice08.homework;

import java.util.Locale;

class Vector2D {
    private double x;
    private double y;

    public Vector2D(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double getX() { return x; }
    public double getY() { return y; }

    public double getLength() {
        return Math.sqrt(x * x + y * y);
    }

    public double dotProduct(Vector2D other) {
        return x * other.x + y * other.y;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "Vector2D(%.2f; %.2f) |L|=%.2f", x, y, getLength());
    }
}

class Vector3D extends Vector2D {
    private double z;

    public Vector3D(double x, double y, double z) {
        super(x, y);
        this.z = z;
    }

    public double getZ() { return z; }

    @Override
    public double getLength() {
        return Math.sqrt(getX() * getX() + getY() * getY() + z * z);
    }

    public double dotProduct(Vector3D other) {
        return super.dotProduct(other) + z * other.z;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "Vector3D(%.2f; %.2f; %.2f) |L|=%.2f", getX(), getY(), z, getLength());
    }
}

class ForceVector3D extends Vector3D {
    private String forceName;

    public ForceVector3D(String forceName, double fx, double fy, double fz) {
        super(fx, fy, fz);
        this.forceName = forceName;
    }

    public double calculateWork(Vector3D displacement) {
        return super.dotProduct(displacement);
    }

    public double calculateAcceleration(double massKg) {
        return massKg > 0 ? getLength() / massKg : 0.0;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "Force[%s: (%.2f; %.2f; %.2f), |F|=%.2f Н]",
                forceName, getX(), getY(), getZ(), getLength());
    }
}

public class Task3Vector3DHierarchy {
    public static void main(String[] args) {
        Vector2D v2 = new Vector2D(3.0, 4.0);
        Vector3D v3 = new Vector3D(3.0, 4.0, 12.0);
        Vector3D displacement = new Vector3D(2.0, 0.0, 5.0);
        ForceVector3D force = new ForceVector3D("Тяга ракети", 3.0, 4.0, 12.0);

        System.out.println(v2);
        System.out.println(v3);
        System.out.println("Переміщення S: " + displacement);
        System.out.println(force);
        System.out.printf(Locale.US, "Робота A = F * S = %.2f Дж%n", force.calculateWork(displacement));
        System.out.printf(Locale.US, "Прискорення (m = 2.5 кг): %.2f м/с^2%n", force.calculateAcceleration(2.5));
    }
}
