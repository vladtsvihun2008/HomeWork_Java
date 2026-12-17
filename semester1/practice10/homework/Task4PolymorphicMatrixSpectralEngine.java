package semester1.practice10.homework;

import java.util.Locale;

final class Matrix2D {
    private final int rows;
    private final int cols;
    private final double[][] data;

    public Matrix2D(double[][] source) {
        this.rows = source.length;
        this.cols = source[0].length;
        this.data = new double[rows][cols];
        for (int i = 0; i < rows; i++) {
            System.arraycopy(source[i], 0, this.data[i], 0, cols);
        }
    }

    public int getRows() { return rows; }
    public int getCols() { return cols; }
    public double get(int r, int c) { return data[r][c]; }

    public double[][] getDataCopy() {
        double[][] copy = new double[rows][cols];
        for (int i = 0; i < rows; i++) {
            System.arraycopy(data[i], 0, copy[i], 0, cols);
        }
        return copy;
    }

    public double getTrace() {
        double sum = 0.0;
        for (int i = 0; i < rows && i < cols; i++) {
            sum += data[i][i];
        }
        return sum;
    }

    public double getFrobeniusNorm() {
        double sum = 0.0;
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                sum += data[i][j] * data[i][j];
            }
        }
        return Math.sqrt(sum);
    }

    public double getDeterminant() {
        if (rows == 2 && cols == 2) {
            return data[0][0] * data[1][1] - data[0][1] * data[1][0];
        }
        if (rows == 3 && cols == 3) {
            return data[0][0] * data[1][1] * data[2][2]
                    + data[0][1] * data[1][2] * data[2][0]
                    + data[0][2] * data[1][0] * data[2][1]
                    - data[0][2] * data[1][1] * data[2][0]
                    - data[0][0] * data[1][2] * data[2][1]
                    - data[0][1] * data[1][0] * data[2][2];
        }
        return 0.0;
    }

    public double maxAbsDifference(Matrix2D other) {
        double max = 0.0;
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                double diff = Math.abs(data[i][j] - other.data[i][j]);
                if (diff > max) max = diff;
            }
        }
        return max;
    }
}

interface InvertibleOperator {
    Matrix2D applyInverse(Matrix2D transformed);
}

interface OrthogonalOperator extends InvertibleOperator {
    default boolean verifyNormInvariance(Matrix2D before, Matrix2D after) {
        return Math.abs(before.getFrobeniusNorm() - after.getFrobeniusNorm()) < 1e-6;
    }
}

abstract class MatrixOp {
    private final String operatorName;

    public MatrixOp(String operatorName) {
        this.operatorName = operatorName;
    }

    public String getName() { return operatorName; }
    public abstract boolean canApply(Matrix2D m);
    protected abstract Matrix2D transform(Matrix2D m);

    public final Matrix2D execute(Matrix2D m) {
        if (m == null || !canApply(m)) return m;
        Matrix2D result = transform(m);
        if (this instanceof OrthogonalOperator ort) {
            boolean saved = ort.verifyNormInvariance(m, result);
            System.out.printf(" [ортогональний, норма=%.4f, збережена=%b]", result.getFrobeniusNorm(), saved);
        }
        return result;
    }
}

class ScaleOp extends MatrixOp implements InvertibleOperator {
    private final double factor;

    public ScaleOp(double factor) {
        super("Scale(x" + factor + ")");
        this.factor = factor;
    }

    @Override
    public boolean canApply(Matrix2D m) { return factor != 0.0; }

    @Override
    protected Matrix2D transform(Matrix2D m) {
        double[][] result = m.getDataCopy();
        for (int i = 0; i < result.length; i++) {
            for (int j = 0; j < result[i].length; j++) {
                result[i][j] *= factor;
            }
        }
        return new Matrix2D(result);
    }

    @Override
    public Matrix2D applyInverse(Matrix2D transformed) {
        double[][] result = transformed.getDataCopy();
        for (int i = 0; i < result.length; i++) {
            for (int j = 0; j < result[i].length; j++) {
                result[i][j] /= factor;
            }
        }
        return new Matrix2D(result);
    }
}

class TransposeOp extends MatrixOp implements OrthogonalOperator {
    public TransposeOp() { super("Transpose(A^T)"); }

    @Override
    public boolean canApply(Matrix2D m) { return true; }

    @Override
    protected Matrix2D transform(Matrix2D m) {
        double[][] result = new double[m.getCols()][m.getRows()];
        for (int i = 0; i < m.getRows(); i++) {
            for (int j = 0; j < m.getCols(); j++) {
                result[j][i] = m.get(i, j);
            }
        }
        return new Matrix2D(result);
    }

    @Override
    public Matrix2D applyInverse(Matrix2D transformed) {
        return transform(transformed);
    }
}

class GivensOp extends MatrixOp implements OrthogonalOperator {
    private final double angleRadians;

    public GivensOp(double angleRadians) {
        super(String.format(Locale.US, "GivensRotation(%.1f°)", Math.toDegrees(angleRadians)));
        this.angleRadians = angleRadians;
    }

    private Matrix2D rotate(Matrix2D m, double angle) {
        double[][] result = m.getDataCopy();
        double cos = Math.cos(angle);
        double sin = Math.sin(angle);
        for (int j = 0; j < m.getCols(); j++) {
            double a = result[0][j];
            double b = result[1][j];
            result[0][j] = cos * a - sin * b;
            result[1][j] = sin * a + cos * b;
        }
        return new Matrix2D(result);
    }

    @Override
    public boolean canApply(Matrix2D m) { return m.getRows() >= 2; }

    @Override
    protected Matrix2D transform(Matrix2D m) {
        return rotate(m, angleRadians);
    }

    @Override
    public Matrix2D applyInverse(Matrix2D transformed) {
        return rotate(transformed, -angleRadians);
    }
}

public class Task4PolymorphicMatrixSpectralEngine {
    private static void printMatrix(Matrix2D m) {
        for (int i = 0; i < m.getRows(); i++) {
            System.out.print("  [");
            for (int j = 0; j < m.getCols(); j++) {
                System.out.printf(j == 0 ? "%9.4f" : "%10.4f", m.get(i, j));
            }
            System.out.println(" ]");
        }
    }

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);

        Matrix2D x0 = new Matrix2D(new double[][]{{3.0, 4.0}, {0.0, 5.0}});
        System.out.printf("Початкова матриця X0 (%dx%d, норма=%.4f, слід=%.2f, det=%.2f):%n",
                x0.getRows(), x0.getCols(), x0.getFrobeniusNorm(), x0.getTrace(), x0.getDeterminant());
        printMatrix(x0);

        MatrixOp[] forward = {
            new ScaleOp(2.0),
            new TransposeOp(),
            new GivensOp(Math.toRadians(60.0))
        };

        System.out.println("\nПрямий хід:");
        Matrix2D current = x0;
        for (int i = 0; i < forward.length; i++) {
            MatrixOp op = forward[i];
            System.out.print((i + 1) + ". " + op.getName());
            current = op.execute(current);
            System.out.printf(" -> норма=%.4f, det=%.2f%n", current.getFrobeniusNorm(), current.getDeterminant());
        }
        System.out.println("Після конвеєра:");
        printMatrix(current);

        for (int i = forward.length - 1; i >= 0; i--) {
            if (forward[i] instanceof InvertibleOperator inv) {
                current = inv.applyInverse(current);
            }
        }
        System.out.println("\nВідновлена матриця:");
        printMatrix(current);

        double error = x0.maxAbsDifference(current);
        System.out.printf("Похибка відновлення: %.2e%n", error);
    }
}
