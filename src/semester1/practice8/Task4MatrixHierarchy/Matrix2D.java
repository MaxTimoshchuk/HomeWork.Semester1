package semester1.practice8.Task4MatrixHierarchy;

public class Matrix2D {
    protected double[][] data;
    private int rows;
    private int cols;

    public Matrix2D(double[][] source) {
        this.rows = source.length;
        this.cols = source[0].length;
        this.data = new double[rows][cols];
        for (int i = 0; i < rows; i++) {
            if (source[i] == null || source[i].length != cols) {
                throw new IllegalArgumentException("Рядки матриці мають різну довжину");
            }
            System.arraycopy(source[i], 0, data[i], 0, cols); // глибока копія
        }
    }

    public int getRows() { return rows; }

    public int getCols() { return cols; }

    private void checkIndexes(int r, int c) {
    }

    public double getElement(int r, int c) {
        checkIndexes(r, c);
        return data[r][c];
    }

    public void setElement(int r, int c, double val) {
        checkIndexes(r, c);
        data[r][c] = val;
    }

    public double getSum() {
        double sum = 0;
        for (double[] row : data) {
            for (double v : row) sum += v;
        }
        return sum;
    }

    public double getMaxElement() {
        double max = data[0][0];
        for (double[] row : data) {
            for (double v : row) {
                if (v > max) max = v;
            }
        }
        return max;
    }

    protected static String fmt(double v) {
        return String.format("%7.2f", v);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < rows; i++) {
            sb.append("[");
            for (int o = 0; o < cols; o++) {
                if (o > 0) sb.append(" ");
                sb.append(fmt(data[i][o]));
            }
            sb.append(" ]\n");
        }
        return sb.toString();
    }
}
