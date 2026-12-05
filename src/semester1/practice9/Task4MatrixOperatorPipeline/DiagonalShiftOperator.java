package semester1.practice9.Task4MatrixOperatorPipeline;

public class DiagonalShiftOperator extends AbstractMatrixOperator {
    private final double lambda;

    public DiagonalShiftOperator(double lambda) {
        super(String.format("DiagonalShift(%+.1f*I)", lambda));
        this.lambda = lambda;
    }

    @Override
    public boolean isApplicable(EncapsulatedMatrix input) { return input.isSquare(); }

    @Override
    public EncapsulatedMatrix apply(EncapsulatedMatrix input) {
        double[][] data = input.getGridCopy();
        for (int i = 0; i < data.length; i++) data[i][i] += lambda;
        return new EncapsulatedMatrix(data);
    }
}
