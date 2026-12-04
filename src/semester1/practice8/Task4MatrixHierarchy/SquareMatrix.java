package semester1.practice8.Task4MatrixHierarchy;

public class SquareMatrix extends Matrix2D {

    public SquareMatrix(double[][] source) {
        super(source);
        if (getRows() != getCols()) {
            System.out.println("Попередження: матриця " + getRows() + "x" + getCols() + " не є квадратною!");
        }
    }

    public int getDimension() {
        return getRows();
    }

    public double getTrace() {
        double trace = 0;
        int n = Math.min(getRows(), getCols());
        for (int i = 0; i < n; i++) trace += data[i][i];
        return trace;
    }

    public boolean isSymmetric() {
        if (getRows() != getCols()) return false;
        for (int i = 0; i < getRows(); i++) {
            for (int j = i + 1; j < getCols(); j++) {
                if (data[i][j] != data[j][i]) return false;
            }
        }
        return true;
    }

    public double getDeterminant() {
        if (getRows() != getCols()) return 0.0;
        int n = getRows();
        if (n == 2) {
            return data[0][0] * data[1][1] - data[0][1] * data[1][0];
        }
        if (n == 3) {
            return data[0][0] * data[1][1] * data[2][2] + data[0][1] * data[1][2] * data[2][0] + data[0][2] * data[1][0] * data[2][1] - data[0][2] * data[1][1] * data[2][0] - data[0][0] * data[1][2] * data[2][1] - data[0][1] * data[1][0] * data[2][2];
        }
        return 0.0;
    }

    @Override
    public String toString() {
        return super.toString()
                + String.format("Характеристики SquareMatrix: Розмір = %dx%d | Слід (Trace) = %.2f | Симетрична = %b | det(A) = %.2f",
                getDimension(), getDimension(), getTrace(), isSymmetric(), getDeterminant());
    }
}
