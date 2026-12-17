package semester1.practice09.homework;

import java.util.Locale;

class Point2D {
    private double x;
    private double y;

    public Point2D(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public Point2D(Point2D other) {
        this.x = other.x;
        this.y = other.y;
    }

    public void translate(double dx, double dy) {
        x += dx;
        y += dy;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "(%.2f; %.2f)", x, y);
    }
}

abstract class Shape2D {
    private final String name;
    private final Point2D anchorPoint;

    public Shape2D(String name, Point2D anchorPoint) {
        this.name = name;
        this.anchorPoint = anchorPoint != null ? new Point2D(anchorPoint) : new Point2D(0, 0);
    }

    public String getName() { return name; }
    public Point2D getAnchorPoint() { return new Point2D(anchorPoint); }
    public void moveBy(double dx, double dy) { anchorPoint.translate(dx, dy); }

    public abstract double getArea();
    public abstract double getPerimeter();
}

class Circle2D extends Shape2D {
    private final double radius;

    public Circle2D(String name, Point2D center, double radius) {
        super(name, center);
        this.radius = radius > 0 ? radius : 1.0;
    }

    @Override
    public double getArea() { return Math.PI * radius * radius; }

    @Override
    public double getPerimeter() { return 2 * Math.PI * radius; }

    @Override
    public String toString() {
        return String.format(Locale.US, "Circle2D[%s, center=%s, r=%.2f, S=%.2f, P=%.2f]",
                getName(), getAnchorPoint(), radius, getArea(), getPerimeter());
    }
}

class Rectangle2D extends Shape2D {
    private final double width;
    private final double height;

    public Rectangle2D(String name, Point2D center, double width, double height) {
        super(name, center);
        this.width = width > 0 ? width : 1.0;
        this.height = height > 0 ? height : 1.0;
    }

    @Override
    public double getArea() { return width * height; }

    @Override
    public double getPerimeter() { return 2 * (width + height); }

    @Override
    public String toString() {
        return String.format(Locale.US, "Rectangle2D[%s, center=%s, %.2fx%.2f, S=%.2f, P=%.2f]",
                getName(), getAnchorPoint(), width, height, getArea(), getPerimeter());
    }
}

class RightTriangle2D extends Shape2D {
    private final double legA;
    private final double legB;

    public RightTriangle2D(String name, Point2D center, double legA, double legB) {
        super(name, center);
        this.legA = legA > 0 ? legA : 1.0;
        this.legB = legB > 0 ? legB : 1.0;
    }

    public double getHypotenuse() {
        return Math.hypot(legA, legB);
    }

    @Override
    public double getArea() { return legA * legB / 2.0; }

    @Override
    public double getPerimeter() { return legA + legB + getHypotenuse(); }

    @Override
    public String toString() {
        return String.format(Locale.US, "RightTriangle2D[%s, center=%s, a=%.2f, b=%.2f, c=%.2f, S=%.2f, P=%.2f]",
                getName(), getAnchorPoint(), legA, legB, getHypotenuse(), getArea(), getPerimeter());
    }
}

class GeometryCanvas {
    private final String title;
    private final Shape2D[] shapes;
    private int count;

    public GeometryCanvas(String title, int capacity) {
        this.title = title;
        this.shapes = new Shape2D[Math.max(1, capacity)];
    }

    public boolean addShape(Shape2D shape) {
        if (shape == null || count >= shapes.length) {
            return false;
        }
        shapes[count++] = shape;
        return true;
    }

    public double getTotalArea() {
        double sum = 0.0;
        for (int i = 0; i < count; i++) {
            sum += shapes[i].getArea();
        }
        return sum;
    }

    public double getTotalPerimeter() {
        double sum = 0.0;
        for (int i = 0; i < count; i++) {
            sum += shapes[i].getPerimeter();
        }
        return sum;
    }

    public Shape2D findLargestShape() {
        if (count == 0) return null;
        Shape2D largest = shapes[0];
        for (int i = 1; i < count; i++) {
            if (shapes[i].getArea() > largest.getArea()) {
                largest = shapes[i];
            }
        }
        return largest;
    }

    public void moveAllShapes(double dx, double dy) {
        for (int i = 0; i < count; i++) {
            shapes[i].moveBy(dx, dy);
        }
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Полотно '").append(title).append("' (").append(count).append("/").append(shapes.length).append("):\n");
        for (int i = 0; i < count; i++) {
            sb.append("  ").append(i + 1).append(". ").append(shapes[i]).append("\n");
        }
        sb.append(String.format(Locale.US, "Сумарна площа: %.2f%n", getTotalArea()));
        sb.append(String.format(Locale.US, "Сумарний периметр: %.2f%n", getTotalPerimeter()));
        Shape2D largest = findLargestShape();
        if (largest != null) {
            sb.append(String.format(Locale.US, "Найбільша фігура: %s (S = %.2f)", largest.getName(), largest.getArea()));
        }
        return sb.toString();
    }
}

public class Task1CompositeShapesCanvas {
    public static void main(String[] args) {
        GeometryCanvas canvas = new GeometryCanvas("Інженерне креслення №1", 5);

        Point2D shared = new Point2D(0, 0);
        Circle2D circle = new Circle2D("Коло-А", shared, 5.0);
        shared.translate(100, 100);
        canvas.addShape(circle);

        canvas.addShape(new Rectangle2D("Плита-Б", new Point2D(10, 5), 4.0, 6.0));
        canvas.addShape(new RightTriangle2D("Клин-В", new Point2D(-3, 2), 3.0, 4.0));

        System.out.println(canvas);

        canvas.moveAllShapes(5.0, -2.0);
        System.out.println("\nПісля зсуву на (5.0; -2.0) центр 'Коло-А': " + circle.getAnchorPoint());
    }
}
