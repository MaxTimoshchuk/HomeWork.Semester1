package semester1.practice9.Task4MatrixOperatorPipeline;

public class MultiplyByMatrixOperator extends AbstractMatrixOperator {
    private final EncapsulatedMatrix rightMatrix;

    public MultiplyByMatrixOperator(EncapsulatedMatrix rightMatrix) {
        super("MultiplyBy(B " + rightMatrix.getRows() + "x" + rightMatrix.getCols() + ")");
        this.rightMatrix = rightMatrix;
    }

    @Override
    public boolean isApplicable(EncapsulatedMatrix input) {
        return input.getCols() == rightMatrix.getRows();
    }
    @Override
    public EncapsulatedMatrix apply(EncapsulatedMatrix input) {
        int m = input.getRows();
        int n = input.getCols();
        int p = rightMatrix.getCols();
        double[][] c = new double[m][p];
        for (int i = 0; i < m; i++)
            for (int o = 0; o < p; o++) {
                double sum = 0;
                for (int u = 0; u < n; u++) {
                    sum += input.getElement(i, u) * rightMatrix.getElement(u, o);
                }
                c[i][o] = sum;
            }
        return new EncapsulatedMatrix(c);
    }
}
