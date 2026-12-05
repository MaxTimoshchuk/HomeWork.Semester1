package semester1.practice9.Task4MatrixOperatorPipeline;

public class EncapsulatedMatrix {
    private final int rows;
    private final int cols;
    private final double[][] grid;

    public EncapsulatedMatrix(double[][] source) {
        if (source == null || source.length == 0 || source[0] == null || source[0].length == 0) {
            throw new IllegalArgumentException("Матриця не може бути порожньою");
        }
        this.rows = source.length;
        this.cols = source[0].length;
        this.grid = new double[rows][cols];
        for (int i = 0; i < rows; i++) {
            if (source[i] == null || source[i].length != cols) {
                throw new IllegalArgumentException("Рядки матриці мають різну довжину");
            }
            System.arraycopy(source[i], 0, grid[i], 0, cols);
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
            throw new IndexOutOfBoundsException(
                    "Індекс (" + r + ", " + c + ") поза межами матриці " + rows + "x" + cols);
        }
        return grid[r][c];
    }

    public boolean isSquare() { return rows == cols; }

    public double getTrace() {
        if (!isSquare()) {
            throw new UnsupportedOperationException("Слід визначений лише для квадратних матриць");
        }
        double sum = 0;
        for (int i = 0; i < rows; i++) sum += grid[i][i];
        return sum;
    }
    public double getFrobeniusNorm() {
        double sum = 0;
        for (int i = 0; i < rows; i++)
            for (int j = 0; j < cols; j++)
                sum += grid[i][j] * grid[i][j];
        return Math.sqrt(sum);
    }

    public boolean hasDeterminant() {
        return isSquare() && (rows == 2 || rows == 3);
    }

    public double getDeterminant() {
        if (!hasDeterminant()) {
            throw new UnsupportedOperationException("Визначник реалізовано лише для 2x2 та 3x3");
        }
        if (rows == 2) {
            return grid[0][0] * grid[1][1] - grid[0][1] * grid[1][0];
        }
        return grid[0][0] * grid[1][1] * grid[2][2]
                + grid[0][1] * grid[1][2] * grid[2][0]
                + grid[0][2] * grid[1][0] * grid[2][1]
                - grid[0][2] * grid[1][1] * grid[2][0]
                - grid[0][0] * grid[1][2] * grid[2][1]
                - grid[0][1] * grid[1][0] * grid[2][2];
    }
    public String getSummary() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("%dx%d | Норма Фробеніуса: %.2f", rows, cols, getFrobeniusNorm()));
        if (isSquare()) {
            sb.append(String.format(" | Слід: %.2f", getTrace()));
        }
        if (hasDeterminant()) {
            sb.append(String.format(" | det: %.2f", getDeterminant()));
        }
        return sb.toString();
    }
    public String getTable() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < rows; i++) {
            sb.append("  [");
            for (int j = 0; j < cols; j++) {
                sb.append(String.format(j == 0 ? "%7.2f" : " %7.2f", grid[i][j]));
            }
            sb.append(" ]\n");
        }
        return sb.toString();
    }
    @Override
    public String toString() {
        return "Матриця (" + getSummary() + "):\n" + getTable();
    }
}

