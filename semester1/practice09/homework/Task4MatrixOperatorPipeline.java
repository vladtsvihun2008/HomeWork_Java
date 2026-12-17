package semester1.practice09.homework;

import java.util.Locale;

class Matrix {
    private final int rows;
    private final int cols;
    private final double[][] grid;

    public Matrix(double[][] source) {
        this.rows = source.length;
        this.cols = source[0].length;
        this.grid = new double[rows][cols];
        for (int i = 0; i < rows; i++) {
            System.arraycopy(source[i], 0, this.grid[i], 0, cols);
        }
    }

    public int getRows() { return rows; }
    public int getCols() { return cols; }

    public double[][] getGridCopy() {
        double[][] copy = new double[rows][cols];
        for (int i = 0; i < rows; i++) {
            System.arraycopy(grid[i], 0, copy[i], 0, cols);
        }
        return copy;
    }

    public double getElement(int r, int c) {
        if (r < 0 || r >= rows || c < 0 || c >= cols) {
            return 0.0;
        }
        return grid[r][c];
    }

    public boolean isSquare() { return rows == cols; }

    public double getTrace() {
        double sum = 0.0;
        int n = Math.min(rows, cols);
        for (int i = 0; i < n; i++) {
            sum += grid[i][i];
        }
        return sum;
    }

    public double getFrobeniusNorm() {
        double sum = 0.0;
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                sum += grid[i][j] * grid[i][j];
            }
        }
        return Math.sqrt(sum);
    }

    public double getDeterminant() {
        if (!isSquare()) return 0.0;
        if (rows == 2) {
            return grid[0][0] * grid[1][1] - grid[0][1] * grid[1][0];
        }
        if (rows == 3) {
            return grid[0][0] * grid[1][1] * grid[2][2]
                    + grid[0][1] * grid[1][2] * grid[2][0]
                    + grid[0][2] * grid[1][0] * grid[2][1]
                    - grid[0][2] * grid[1][1] * grid[2][0]
                    - grid[0][0] * grid[1][2] * grid[2][1]
                    - grid[0][1] * grid[1][0] * grid[2][2];
        }
        return 0.0;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format(Locale.US, "Матриця %dx%d (норма=%.2f", rows, cols, getFrobeniusNorm()));
        if (isSquare()) {
            sb.append(String.format(Locale.US, ", слід=%.2f, det=%.2f", getTrace(), getDeterminant()));
        }
        sb.append("):\n");
        for (int i = 0; i < rows; i++) {
            sb.append("  [");
            for (int j = 0; j < cols; j++) {
                sb.append(String.format(Locale.US, j == 0 ? "%7.2f" : " %7.2f", grid[i][j]));
            }
            sb.append(" ]\n");
        }
        return sb.toString();
    }
}

abstract class MatrixOp {
    private final String operatorName;

    public MatrixOp(String operatorName) {
        this.operatorName = operatorName;
    }

    public String getOperatorName() { return operatorName; }
    public abstract boolean isApplicable(Matrix input);
    public abstract Matrix apply(Matrix input);

    public final Matrix executeSafely(Matrix input) {
        if (input != null && isApplicable(input)) {
            return apply(input);
        }
        System.out.println("Оператор '" + operatorName + "' не застосовний до цієї матриці.");
        return input;
    }
}

class ScaleOp extends MatrixOp {
    private final double scaleFactor;

    public ScaleOp(double scaleFactor) {
        super(String.format(Locale.US, "Scale(x%.1f)", scaleFactor));
        this.scaleFactor = scaleFactor;
    }

    @Override
    public boolean isApplicable(Matrix input) { return true; }

    @Override
    public Matrix apply(Matrix input) {
        double[][] source = input.getGridCopy();
        for (int i = 0; i < source.length; i++) {
            for (int j = 0; j < source[0].length; j++) {
                source[i][j] *= scaleFactor;
            }
        }
        return new Matrix(source);
    }
}

class TransposeOp extends MatrixOp {
    public TransposeOp() { super("Transpose(A^T)"); }

    @Override
    public boolean isApplicable(Matrix input) { return true; }

    @Override
    public Matrix apply(Matrix input) {
        int rows = input.getRows();
        int cols = input.getCols();
        double[][] source = new double[cols][rows];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                source[j][i] = input.getElement(i, j);
            }
        }
        return new Matrix(source);
    }
}

class ShiftOp extends MatrixOp {
    private final double lambda;

    public ShiftOp(double lambda) {
        super(String.format(Locale.US, "DiagonalShift(%+.1f*I)", lambda));
        this.lambda = lambda;
    }

    @Override
    public boolean isApplicable(Matrix input) { return input.isSquare(); }

    @Override
    public Matrix apply(Matrix input) {
        double[][] source = input.getGridCopy();
        for (int i = 0; i < source.length; i++) {
            source[i][i] += lambda;
        }
        return new Matrix(source);
    }
}

class MultiplyOp extends MatrixOp {
    private final Matrix rightMatrix;

    public MultiplyOp(Matrix rightMatrix) {
        super("Multiply(A x B)");
        this.rightMatrix = rightMatrix;
    }

    @Override
    public boolean isApplicable(Matrix input) {
        return input.getCols() == rightMatrix.getRows();
    }

    @Override
    public Matrix apply(Matrix input) {
        int rows = input.getRows();
        int inner = input.getCols();
        int cols = rightMatrix.getCols();
        double[][] source = new double[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                double sum = 0.0;
                for (int k = 0; k < inner; k++) {
                    sum += input.getElement(i, k) * rightMatrix.getElement(k, j);
                }
                source[i][j] = sum;
            }
        }
        return new Matrix(source);
    }
}

class MatrixPipeline {
    private final MatrixOp[] stages;
    private int stageCount;

    public MatrixPipeline(int capacity) {
        this.stages = new MatrixOp[Math.max(1, capacity)];
    }

    public void addStage(MatrixOp op) {
        if (op != null && stageCount < stages.length) {
            stages[stageCount++] = op;
        }
    }

    public Matrix runPipeline(Matrix initial) {
        Matrix current = initial;
        for (int i = 0; i < stageCount; i++) {
            current = stages[i].executeSafely(current);
            System.out.println("Крок " + (i + 1) + ": " + stages[i].getOperatorName());
            System.out.print(current);
            if (i < stageCount - 1) System.out.println();
        }
        return current;
    }
}

public class Task4MatrixOperatorPipeline {
    public static void main(String[] args) {
        double[][] source = {{1.0, 2.0}, {3.0, 4.0}};
        Matrix x0 = new Matrix(source);
        System.out.print("Початкова ");
        System.out.println(x0);

        source[0][0] = 999.0;
        System.out.println("Після зміни source[0][0] = 999, X0[0][0] = " + x0.getElement(0, 0) + "\n");

        MatrixPipeline pipeline = new MatrixPipeline(4);
        pipeline.addStage(new ScaleOp(2.0));
        pipeline.addStage(new TransposeOp());
        pipeline.addStage(new ShiftOp(3.0));
        pipeline.addStage(new MultiplyOp(new Matrix(new double[][]{{1.0, 0.0}, {0.0, 1.0}})));

        pipeline.runPipeline(x0);
    }
}
