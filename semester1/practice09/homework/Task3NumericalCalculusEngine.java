package semester1.practice09.homework;

import java.util.Locale;

abstract class Function1D {
    private final String expressionName;

    public Function1D(String expressionName) {
        this.expressionName = expressionName;
    }

    public String getExpressionName() { return expressionName; }

    public abstract double evaluate(double x);
    public abstract double analyticDerivative(double x);

    public final double numericalDerivative(double x) {
        double h = 1e-5;
        return (evaluate(x + h) - evaluate(x - h)) / (2 * h);
    }

    public final double getDerivativeError(double x) {
        return Math.abs(analyticDerivative(x) - numericalDerivative(x));
    }

    public final double integrateTrapezoidal(double a, double b, int intervals) {
        if (intervals <= 0) {
            intervals = 1000;
        }
        double dx = (b - a) / intervals;
        double sum = (evaluate(a) + evaluate(b)) / 2.0;
        for (int i = 1; i < intervals; i++) {
            sum += evaluate(a + i * dx);
        }
        return sum * dx;
    }
}

class Polynomial extends Function1D {
    private final double[] coeffs;

    public Polynomial(String expressionName, double[] coeffs) {
        super(expressionName);
        this.coeffs = coeffs == null ? new double[0] : coeffs.clone();
    }

    @Override
    public double evaluate(double x) {
        double sum = 0.0;
        for (int i = 0; i < coeffs.length; i++) {
            sum += coeffs[i] * Math.pow(x, i);
        }
        return sum;
    }

    @Override
    public double analyticDerivative(double x) {
        double sum = 0.0;
        for (int i = 1; i < coeffs.length; i++) {
            sum += i * coeffs[i] * Math.pow(x, i - 1);
        }
        return sum;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Многочлен ");
        sb.append(getExpressionName()).append(" = ");
        for (int i = 0; i < coeffs.length; i++) {
            if (i > 0) sb.append(" + ");
            sb.append(String.format(Locale.US, "%.2f", coeffs[i]));
            if (i == 1) sb.append("*x");
            else if (i > 1) sb.append("*x^").append(i);
        }
        return sb.toString();
    }
}

class SineWave extends Function1D {
    private final double amplitude;
    private final double omega;
    private final double phase;

    public SineWave(String expressionName, double amplitude, double omega, double phase) {
        super(expressionName);
        this.amplitude = amplitude;
        this.omega = omega;
        this.phase = phase;
    }

    @Override
    public double evaluate(double x) {
        return amplitude * Math.sin(omega * x + phase);
    }

    @Override
    public double analyticDerivative(double x) {
        return amplitude * omega * Math.cos(omega * x + phase);
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "Функція %s = %.2f*sin(%.2f*x + %.2f)",
                getExpressionName(), amplitude, omega, phase);
    }
}

class CompositeFunction extends Function1D {
    private final Function1D outer;
    private final Function1D inner;

    public CompositeFunction(Function1D outer, Function1D inner) {
        super(outer.getExpressionName() + "(" + inner.getExpressionName() + ")");
        this.outer = outer;
        this.inner = inner;
    }

    @Override
    public double evaluate(double x) {
        return outer.evaluate(inner.evaluate(x));
    }

    @Override
    public double analyticDerivative(double x) {
        return outer.analyticDerivative(inner.evaluate(x)) * inner.analyticDerivative(x);
    }

    @Override
    public String toString() {
        return "Композиція " + getExpressionName();
    }
}

public class Task3NumericalCalculusEngine {
    public static void main(String[] args) {
        Polynomial g = new Polynomial("g(x)", new double[]{1.0, 0.0, 1.0});
        System.out.println(g);
        System.out.printf(Locale.US, "g(2.0) = %.2f%n", g.evaluate(2.0));
        System.out.printf(Locale.US, "g'(2.0): аналітична = %.6f, чисельна = %.6f (похибка %.2e)%n",
                g.analyticDerivative(2.0), g.numericalDerivative(2.0), g.getDerivativeError(2.0));
        System.out.printf(Locale.US, "Інтеграл на [0; 3] (N=1000): %.4f (точне значення 12.0)%n%n",
                g.integrateTrapezoidal(0.0, 3.0, 1000));

        SineWave f = new SineWave("f(x)", 2.0, 1.0, 0.0);
        System.out.println(f);
        System.out.printf(Locale.US, "Інтеграл на [0; 3.1416] (N=1000): %.4f%n%n",
                f.integrateTrapezoidal(0.0, 3.1416, 1000));

        CompositeFunction h = new CompositeFunction(f, g);
        System.out.println(h + " = 2*sin(x^2 + 1), x = 1.50:");
        System.out.printf(Locale.US, "H(1.50) = %.6f%n", h.evaluate(1.5));
        System.out.printf(Locale.US, "H'(1.50) аналітична = %.6f, чисельна = %.6f (різниця %.2e)%n",
                h.analyticDerivative(1.5), h.numericalDerivative(1.5), h.getDerivativeError(1.5));
    }
}
