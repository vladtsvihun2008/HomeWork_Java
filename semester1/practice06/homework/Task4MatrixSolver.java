package semester1.practice06.homework;

import java.util.Locale;

class MatrixSolver {
    private double[][] data;

    public void setMatrix(double[][] data) {
        this.data = data;
    }

    public void printMatrix() {
        if (data == null) return;
        for (double[] row : data) {
            System.out.print("[ ");
            for (double v : row) {
                System.out.printf(Locale.US, "%6.2f ", v);
            }
            System.out.println("]");
        }
    }

    public double getDeterminant2x2() {
        return data[0][0] * data[1][1] - data[0][1] * data[1][0];
    }

    public double getDeterminant3x3() {
        return data[0][0] * data[1][1] * data[2][2]
                + data[0][1] * data[1][2] * data[2][0]
                + data[0][2] * data[1][0] * data[2][1]
                - data[0][2] * data[1][1] * data[2][0]
                - data[0][0] * data[1][2] * data[2][1]
                - data[0][1] * data[1][0] * data[2][2];
    }

    public void transpose() {
        int rows = data.length;
        int cols = data[0].length;
        double[][] t = new double[cols][rows];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                t[j][i] = data[i][j];
            }
        }
        data = t;
    }

    public void solveSystem2x2(double c1, double c2) {
        double delta = getDeterminant2x2();
        double dx = c1 * data[1][1] - c2 * data[0][1];
        double dy = data[0][0] * c2 - data[1][0] * c1;

        System.out.printf(Locale.US, "Delta = %.2f, Delta_x = %.2f, Delta_y = %.2f%n", delta, dx, dy);

        if (Math.abs(delta) > 1e-9) {
            double x = dx / delta;
            double y = dy / delta;
            System.out.printf(Locale.US, "Розв'язок: x = %.2f, y = %.2f%n", x, y);
        } else if (Math.abs(dx) < 1e-9 && Math.abs(dy) < 1e-9) {
            System.out.println("Система має безліч розв'язків.");
        } else {
            System.out.println("Система не має розв'язків.");
        }
    }
}

public class Task4MatrixSolver {
    public static void main(String[] args) {
        MatrixSolver ms = new MatrixSolver();
        double[][] a = {{2.0, 3.0}, {4.0, -1.0}};
        ms.setMatrix(a);

        System.out.println("Матриця A:");
        ms.printMatrix();
        System.out.printf(Locale.US, "det(A) = %.2f%n%n", ms.getDeterminant2x2());

        ms.transpose();
        System.out.println("Транспонована A^T:");
        ms.printMatrix();
        System.out.println();

        ms.setMatrix(a);
        System.out.println("Система: 2x + 3y = 8, 4x - y = 2");
        ms.solveSystem2x2(8.0, 2.0);

        double[][] c = {{1.0, 2.0, 3.0}, {4.0, 5.0, 6.0}, {7.0, 8.0, 9.0}};
        ms.setMatrix(c);
        System.out.printf(Locale.US, "%nВизначник матриці 3x3 = %.2f%n", ms.getDeterminant3x3());
    }
}
