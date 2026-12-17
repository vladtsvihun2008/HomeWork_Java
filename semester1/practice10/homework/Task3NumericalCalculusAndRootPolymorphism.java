package semester1.practice10.homework;

import java.util.Locale;

interface Evaluable1D {
    double EPSILON = 1e-7;
    double evaluate(double x);
}

interface Integrable1D extends Evaluable1D {
    default double integrateSimpson(double a, double b, int n) {
        if (n < 2) n = 100;
        if (n % 2 != 0) n++;
        double h = (b - a) / n;
        double sum = evaluate(a) + evaluate(b);
        for (int i = 1; i < n; i++) {
            double x = a + i * h;
            sum += (i % 2 == 1 ? 4.0 : 2.0) * evaluate(x);
        }
        return sum * h / 3.0;
    }
}

interface Differentiable1D extends Evaluable1D {
    double derivative(double x);

    default double numericalDerivative(double x) {
        double h = 1e-5;
        return (evaluate(x + h) - evaluate(x - h)) / (2.0 * h);
    }
}

interface NewtonRootFindable extends Differentiable1D {
    default double findRootNewton(double x0, int maxIter) {
        double x = x0;
        for (int i = 0; i < maxIter; i++) {
            if (Math.abs(evaluate(x)) <= EPSILON) break;
            double d = derivative(x);
            if (Math.abs(d) < 1e-12) break;
            x -= evaluate(x) / d;
        }
        return x;
    }
}

abstract class MathFunction implements Integrable1D {
    private final String formulaTitle;

    public MathFunction(String formulaTitle) {
        this.formulaTitle = formulaTitle;
    }

    public final String getFormulaTitle() { return formulaTitle; }
}

final class Polynomial extends MathFunction implements NewtonRootFindable {
    private final double[] coeffs;

    public Polynomial(double[] coeffs) {
        super(buildTitle(coeffs));
        this.coeffs = coeffs.clone();
    }

    private static String buildTitle(double[] coeffs) {
        StringBuilder sb = new StringBuilder(String.format(Locale.US, "P(x) = %.2f", coeffs[0]));
        for (int i = 1; i < coeffs.length; i++) {
            String power = i == 1 ? "x" : "x^" + i;
            String sign = coeffs[i] < 0 ? "-" : "+";
            sb.append(String.format(Locale.US, " %s %.2f*%s", sign, Math.abs(coeffs[i]), power));
        }
        return sb.toString();
    }

    @Override
    public double evaluate(double x) {
        double result = 0.0;
        for (int i = coeffs.length - 1; i >= 0; i--) {
            result = result * x + coeffs[i];
        }
        return result;
    }

    @Override
    public double derivative(double x) {
        double result = 0.0;
        for (int i = coeffs.length - 1; i >= 1; i--) {
            result = result * x + coeffs[i] * i;
        }
        return result;
    }

    public double integrateExact(double a, double b) {
        double value = 0.0;
        for (int i = 0; i < coeffs.length; i++) {
            value += coeffs[i] * (Math.pow(b, i + 1) - Math.pow(a, i + 1)) / (i + 1);
        }
        return value;
    }
}

class DampedCosine extends MathFunction implements NewtonRootFindable {
    private final double amplitude;
    private final double decayRate;
    private final double omega;

    public DampedCosine(double amplitude, double decayRate, double omega) {
        super(String.format(Locale.US, "D(x) = %.2f * exp(-%.2f*x) * cos(%.2f*x)", amplitude, decayRate, omega));
        this.amplitude = amplitude;
        this.decayRate = decayRate;
        this.omega = omega;
    }

    @Override
    public double evaluate(double x) {
        return amplitude * Math.exp(-decayRate * x) * Math.cos(omega * x);
    }

    @Override
    public double derivative(double x) {
        return -amplitude * Math.exp(-decayRate * x)
                * (decayRate * Math.cos(omega * x) + omega * Math.sin(omega * x));
    }
}

class StepFunction extends MathFunction {
    private final double threshold;
    private final double lowValue;
    private final double highValue;

    public StepFunction(double threshold, double lowValue, double highValue) {
        super(String.format(Locale.US, "Step(x) = {%.1f при x < %.1f; %.1f при x >= %.1f}",
                lowValue, threshold, highValue, threshold));
        this.threshold = threshold;
        this.lowValue = lowValue;
        this.highValue = highValue;
    }

    @Override
    public double evaluate(double x) {
        return x < threshold ? lowValue : highValue;
    }
}

public class Task3NumericalCalculusAndRootPolymorphism {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);

        double a = 0.0;
        double b = 3.0;

        MathFunction[] functions = {
            new Polynomial(new double[]{-5.0, -2.0, 0.0, 1.0}),
            new DampedCosine(4.0, 0.5, 2.0),
            new StepFunction(1.5, 2.0, 5.0)
        };

        for (int i = 0; i < functions.length; i++) {
            MathFunction fn = functions[i];
            int n = fn instanceof StepFunction ? 1000 : 100;
            System.out.println((i + 1) + ". " + fn.getFormulaTitle());

            System.out.printf("   Інтеграл Сімпсона [%.1f; %.1f] (N=%d): %.6f",
                    a, b, n, fn.integrateSimpson(a, b, n));
            if (fn instanceof Polynomial poly) {
                System.out.printf(" (точний: %.6f)", poly.integrateExact(a, b));
            }
            System.out.println();

            if (fn instanceof Differentiable1D diff) {
                double x = fn instanceof Polynomial ? 2.0 : 1.0;
                System.out.printf("   Похідна в x=%.1f: аналітична=%.6f, чисельна=%.6f%n",
                        x, diff.derivative(x), diff.numericalDerivative(x));
            }

            if (fn instanceof NewtonRootFindable rootFn) {
                double x0 = fn instanceof Polynomial ? 2.0 : 0.7;
                double root = rootFn.findRootNewton(x0, 50);
                System.out.printf("   Корінь (x0=%.1f): x* = %.7f (f(x*) = %.2e)%n",
                        x0, root, Math.abs(rootFn.evaluate(root)));
            } else {
                System.out.println("   Розривна функція, диференціювання не застосовується.");
            }

            if (i < functions.length - 1) System.out.println();
        }
    }
}
