package semester1.practice08.homework;

import java.util.Locale;

class Matrix2D {
    protected double[][] data;
    private int rows;
    private int cols;

    public Matrix2D(double[][] source) {
        rows = source.length;
        cols = source[0].length;
        data = new double[rows][cols];
        for (int i = 0; i < rows; i++) {
            System.arraycopy(source[i], 0, data[i], 0, cols);
        }
    }

    public int getRows() { return rows; }
    public int getCols() { return cols; }

    protected String formatRow(int r) {
        StringBuilder sb = new StringBuilder("[");
        for (int j = 0; j < cols; j++) {
            sb.append(String.format(Locale.US, j == 0 ? "%7.2f" : " %7.2f", data[r][j]));
        }
        return sb.toString();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < rows; i++) {
            sb.append(formatRow(i)).append(" ]\n");
        }
        return sb.toString();
    }
}

class SquareMatrix extends Matrix2D {
    public SquareMatrix(double[][] source) {
        super(source);
        if (getRows() != getCols()) {
            System.out.println("Попередження: матриця не є квадратною.");
        }
    }

    public int getDimension() { return getRows(); }

    public double getTrace() {
        double trace = 0.0;
        for (int i = 0; i < getDimension(); i++) {
            trace += data[i][i];
        }
        return trace;
    }

    public boolean isSymmetric() {
        int n = getDimension();
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (data[i][j] != data[j][i]) {
                    return false;
                }
            }
        }
        return true;
    }

    public double getDeterminant() {
        int n = getDimension();
        if (n == 2) {
            return data[0][0] * data[1][1] - data[0][1] * data[1][0];
        }
        if (n == 3) {
            return data[0][0] * data[1][1] * data[2][2]
                    + data[0][1] * data[1][2] * data[2][0]
                    + data[0][2] * data[1][0] * data[2][1]
                    - data[0][2] * data[1][1] * data[2][0]
                    - data[0][0] * data[1][2] * data[2][1]
                    - data[0][1] * data[1][0] * data[2][2];
        }
        return 0.0;
    }

    @Override
    public String toString() {
        return super.toString() + String.format(Locale.US,
                "Розмір: %dx%d | Слід: %.2f | Симетрична: %b | det: %.2f",
                getRows(), getCols(), getTrace(), isSymmetric(), getDeterminant());
    }
}

class CramerMatrixSolver extends SquareMatrix {
    private double[] freeTerms;

    public CramerMatrixSolver(double[][] coefficients, double[] freeTerms) {
        super(coefficients);
        this.freeTerms = freeTerms.clone();
    }

    public double[] solve() {
        double delta = getDeterminant();
        if (Math.abs(delta) < 1e-9) {
            return new double[0];
        }
        int n = getDimension();
        double[] roots = new double[n];
        for (int col = 0; col < n; col++) {
            double[][] copy = new double[n][n];
            for (int i = 0; i < n; i++) {
                System.arraycopy(data[i], 0, copy[i], 0, n);
                copy[i][col] = freeTerms[i];
            }
            roots[col] = new SquareMatrix(copy).getDeterminant() / delta;
        }
        return roots;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Система [A | B]:\n");
        for (int i = 0; i < getRows(); i++) {
            sb.append(formatRow(i))
                    .append(String.format(Locale.US, " |%7.2f ]\n", freeTerms[i]));
        }
        sb.append(String.format(Locale.US, "det(A) = %.2f%n", getDeterminant()));
        double[] roots = solve();
        if (roots.length == 0) {
            sb.append("Єдиного розв'язку немає.\n");
        } else {
            sb.append("Розв'язок: ");
            for (int i = 0; i < roots.length; i++) {
                if (i > 0) sb.append(", ");
                sb.append(String.format(Locale.US, "x%d = %.2f", i + 1, roots[i]));
            }
            sb.append("\n");
        }
        return sb.toString();
    }
}

public class Task4MatrixHierarchy {
    public static void main(String[] args) {
        SquareMatrix m = new SquareMatrix(new double[][]{
            {2.0, 1.0, 0.0},
            {1.0, 3.0, 1.0},
            {0.0, 1.0, 2.0}
        });
        System.out.println("Матриця 3x3:");
        System.out.println(m);
        System.out.println();

        CramerMatrixSolver solver = new CramerMatrixSolver(
                new double[][]{{2.0, 3.0}, {4.0, -1.0}},
                new double[]{8.0, 2.0}
        );
        System.out.print(solver);
    }
}
