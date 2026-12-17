package semester1.practice06.homework;

import java.util.Locale;

class Fraction {
    private int numerator;
    private int denominator;

    public void setValues(int num, int den) {
        if (den == 0) {
            System.out.println("Помилка: знаменник не може дорівнювати 0.");
            numerator = num;
            denominator = 1;
            return;
        }
        if (den < 0) {
            numerator = -num;
            denominator = -den;
        } else {
            numerator = num;
            denominator = den;
        }
    }

    private int gcd(int a, int b) {
        a = Math.abs(a);
        b = Math.abs(b);
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    public void simplify() {
        int g = gcd(numerator, denominator);
        if (g != 0) {
            numerator /= g;
            denominator /= g;
        }
    }

    public double toDecimal() {
        return (double) numerator / denominator;
    }

    public void add(int otherNum, int otherDen) {
        numerator = numerator * otherDen + otherNum * denominator;
        denominator = denominator * otherDen;
        simplify();
    }

    @Override
    public String toString() {
        return denominator == 1 ? String.valueOf(numerator) : numerator + "/" + denominator;
    }
}

public class Task1Fraction {
    public static void main(String[] args) {
        Fraction f = new Fraction();
        f.setValues(8, 12);
        System.out.println("Дріб 1: " + f);
        f.simplify();
        System.out.printf(Locale.US, "Після скорочення: %s (%.4f)%n%n", f, f.toDecimal());

        Fraction sum = new Fraction();
        sum.setValues(2, 3);
        sum.add(3, 4);
        System.out.printf(Locale.US, "2/3 + 3/4 = %s (%.4f)%n", sum, sum.toDecimal());
    }
}
