package semester1.practice10.homework;

import java.util.Locale;

interface Scalable2D {
    double MIN_SCALE_FACTOR = 0.1;
    void scale(double factor);
}

interface Rotatable2D {
    void rotate(double deltaDegrees);
    double getRotationAngle();
}

abstract class Shape2D {
    private final String name;
    private final double centerX;
    private final double centerY;

    public Shape2D(String name, double centerX, double centerY) {
        this.name = name;
        this.centerX = centerX;
        this.centerY = centerY;
    }

    public abstract double getArea();
    public abstract double getPerimeter();

    public final double getIsoperimetricQuotient() {
        return 4.0 * Math.PI * getArea() / (getPerimeter() * getPerimeter());
    }

    public String getName() { return name; }
    public double getCenterX() { return centerX; }
    public double getCenterY() { return centerY; }
}

class CircleShape extends Shape2D implements Scalable2D {
    private double radius;

    public CircleShape(String name, double centerX, double centerY, double radius) {
        super(name, centerX, centerY);
        this.radius = radius;
    }

    public double getRadius() { return radius; }

    @Override
    public double getArea() { return Math.PI * radius * radius; }

    @Override
    public double getPerimeter() { return 2.0 * Math.PI * radius; }

    @Override
    public void scale(double factor) {
        radius *= Math.max(factor, MIN_SCALE_FACTOR);
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "CircleShape[%s, center=(%.1f; %.1f), r=%.2f, S=%.2f, P=%.2f, Q=%.4f]",
                getName(), getCenterX(), getCenterY(), radius, getArea(), getPerimeter(), getIsoperimetricQuotient());
    }
}

class RectangleShape extends Shape2D implements Scalable2D, Rotatable2D {
    private double width;
    private double height;
    private double rotationAngle;

    public RectangleShape(String name, double centerX, double centerY, double width, double height) {
        super(name, centerX, centerY);
        this.width = width;
        this.height = height;
    }

    public double getWidth() { return width; }
    public double getHeight() { return height; }

    @Override
    public double getArea() { return width * height; }

    @Override
    public double getPerimeter() { return 2.0 * (width + height); }

    @Override
    public void scale(double factor) {
        double f = Math.max(factor, MIN_SCALE_FACTOR);
        width *= f;
        height *= f;
    }

    @Override
    public void rotate(double deltaDegrees) {
        rotationAngle = (rotationAngle + deltaDegrees) % 360.0;
        if (rotationAngle < 0) {
            rotationAngle += 360.0;
        }
    }

    @Override
    public double getRotationAngle() { return rotationAngle; }

    @Override
    public String toString() {
        return String.format(Locale.US,
                "RectangleShape[%s, center=(%.1f; %.1f), %.2fx%.2f, angle=%.1f°, S=%.2f, P=%.2f, Q=%.4f]",
                getName(), getCenterX(), getCenterY(), width, height, rotationAngle,
                getArea(), getPerimeter(), getIsoperimetricQuotient());
    }
}

final class SquareShape extends Shape2D {
    private final double side;

    public SquareShape(String name, double centerX, double centerY, double side) {
        super(name, centerX, centerY);
        this.side = side;
    }

    @Override
    public double getArea() { return side * side; }

    @Override
    public double getPerimeter() { return 4.0 * side; }

    @Override
    public String toString() {
        return String.format(Locale.US, "SquareShape[%s, center=(%.1f; %.1f), side=%.2f, S=%.2f, P=%.2f, Q=%.4f]",
                getName(), getCenterX(), getCenterY(), side, getArea(), getPerimeter(), getIsoperimetricQuotient());
    }
}

public class Task1PolymorphicShapesAndTransforms {
    public static double calculateTotalArea(Shape2D[] shapes) {
        double total = 0.0;
        for (Shape2D shape : shapes) {
            total += shape.getArea();
        }
        return total;
    }

    public static void transformScene(Shape2D[] shapes, double scaleFactor, double rotateDeg) {
        for (Shape2D shape : shapes) {
            if (shape instanceof Scalable2D scalable) {
                scalable.scale(scaleFactor);
                if (shape instanceof CircleShape circle) {
                    System.out.printf(Locale.US, "  %s масштабовано (r=%.2f)%n", shape.getName(), circle.getRadius());
                } else if (shape instanceof RectangleShape rect) {
                    System.out.printf(Locale.US, "  %s масштабовано (%.2fx%.2f)%n",
                            shape.getName(), rect.getWidth(), rect.getHeight());
                }
            }
            if (shape instanceof Rotatable2D rotatable) {
                rotatable.rotate(rotateDeg);
                System.out.printf(Locale.US, "  %s повернуто на %.1f° (кут: %.1f°)%n",
                        shape.getName(), rotateDeg, rotatable.getRotationAngle());
            }
            if (!(shape instanceof Scalable2D) && !(shape instanceof Rotatable2D)) {
                System.out.println("  " + shape.getName() + " не підтримує трансформації");
            }
        }
    }

    private static void printShapes(Shape2D[] shapes) {
        for (int i = 0; i < shapes.length; i++) {
            System.out.println("  " + (i + 1) + ". " + shapes[i]);
        }
    }

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);

        Shape2D[] shapes = {
            new CircleShape("Коло-Лінза", 0.0, 0.0, 5.0),
            new RectangleShape("Рамка-А", 2.0, 3.0, 4.0, 6.0),
            new SquareShape("Еталон-Квадрат", 10.0, 10.0, 5.0)
        };

        System.out.println("До трансформації:");
        printShapes(shapes);
        System.out.printf("Сумарна площа: %.2f%n%n", calculateTotalArea(shapes));

        System.out.println("Трансформація:");
        transformScene(shapes, 2.0, 45.0);

        System.out.println("\nПісля трансформації:");
        printShapes(shapes);
        System.out.printf("Нова сумарна площа: %.2f%n", calculateTotalArea(shapes));
    }
}
