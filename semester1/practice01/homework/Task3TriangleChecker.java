package semester1.practice01.homework;

public class Task3TriangleChecker {
    public static void main(String[] args) {
        double a = 3.0;
        double b = 4.0;
        double c = 5.0;

        boolean exists = (a + b > c) && (a + c > b) && (b + c > a);
        boolean isEquilateral = (a == b) && (b == c);
        boolean isIsosceles = (a == b) || (b == c) || (a == c);
        boolean isRight = (a * a + b * b == c * c)
                || (a * a + c * c == b * b)
                || (b * b + c * c == a * a);

        System.out.println("Сторони: a=" + a + ", b=" + b + ", c=" + c);
        System.out.println("Існує: " + exists);
        System.out.println("Рівносторонній: " + isEquilateral);
        System.out.println("Рівнобедрений: " + isIsosceles);
        System.out.println("Прямокутний: " + isRight);
    }
}
