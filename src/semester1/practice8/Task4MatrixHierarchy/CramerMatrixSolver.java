package semester1.practice8.Task4MatrixHierarchy;

public class CramerMatrixSolver extends SquareMatrix {
    private double[] freeTerms;

    public CramerMatrixSolver(double[][] coefficients, double[] freeTerms) {
        super(coefficients);
        if (freeTerms == null || freeTerms.length != getRows()) {
            throw new IllegalArgumentException("Кількість вільних членів має дорівнювати кількості рядків матриці");
        }
        this.freeTerms = new double[freeTerms.length];
        System.arraycopy(freeTerms, 0, this.freeTerms, 0, freeTerms.length);
    }
    public double[] solve() {
        int n = getDimension();
        if (getRows() != getCols() || (n != 2 && n != 3)) {
            System.out.println("Метод Крамера підтримує лише системи 2x2 та 3x3.");
            return new double[0];
        }
        double delta = getDeterminant();
        if (Math.abs(delta) < 1e-9) {
            System.out.println("Єдиного розв'язку немає (головний визначник дорівнює 0).");
            return new double[0];
        }
        double[] roots = new double[n];
        for (int k = 0; k < n; k++) {
            double[][] temp = new double[n][n];
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    temp[i][j] = (j == k) ? freeTerms[i] : data[i][j];
                }
            }
            roots[k] = new SquareMatrix(temp).getDeterminant() / delta;
        }
        return roots;
    }
    private boolean verify(double[] roots) {
        for (int i = 0; i < getRows(); i++) {
            double s = 0;
            for (int j = 0; j < getCols(); j++) s += data[i][j] * roots[j];
            if (Math.abs(s - freeTerms[i]) > 1e-6) return false;
        }
        return true;
    }
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        int n = getDimension();

        sb.append("Розширена матриця системи [A | B]:\n");
        for (int i = 0; i < n; i++) {
            sb.append("[");
            for (int o = 0; o < n; o++) {
                sb.append(String.format("%7.2f", data[i][o]));
                if (o < n - 1) {
                    sb.append(" ");
                }
            }
            sb.append(String.format("  |%7.2f ]", freeTerms[i]));
            if (i < n - 1) {
                sb.append("\n");
            }
        }

        double det = getDeterminant();
        sb.append(String.format("%nГоловний визначник det(A) = %.2f%n", det));

        double[] roots = solve();
        if (roots.length > 0) {
            sb.append("Розв'язок системи: ");
            for (int i = 0; i < roots.length; i++) {
                sb.append(String.format("x%d = %.2f", i + 1, roots[i]));
                if (i < roots.length - 1) {
                    sb.append(", ");
                }
            }
            if (verify(roots)) {
                sb.append(" (Перевірка пройдена!)");
            }
        } else {
            sb.append("Розв'язок системи: єдиного розв'язку не існує.");
        }
        return sb.toString();
    }
}
