package semester1.practice9.Task4MatrixOperatorPipeline;

public class TransposeMatrixOperator extends AbstractMatrixOperator {
    public TransposeMatrixOperator() {
        super("Transpose(A^T)");
    }

    @Override
    public boolean isApplicable(EncapsulatedMatrix input) { return true; }

    @Override
    public EncapsulatedMatrix apply(EncapsulatedMatrix input) {
        double[][] result = new double[input.getCols()][input.getRows()];
        for (int i = 0; i < input.getRows(); i++)
            for (int o = 0; o < input.getCols(); o++)
                result[o][i] = input.getElement(i, o);
        return new EncapsulatedMatrix(result);
    }
}

