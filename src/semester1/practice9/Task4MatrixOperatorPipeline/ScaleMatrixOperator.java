package semester1.practice9.Task4MatrixOperatorPipeline;

public class ScaleMatrixOperator extends AbstractMatrixOperator {
    private final double scaleFactor;

    public ScaleMatrixOperator(double scaleFactor) {
        super(String.format("Scale(x%.1f)", scaleFactor));
        this.scaleFactor = scaleFactor;
    }

    @Override
    public boolean isApplicable(EncapsulatedMatrix input) { return true; }

    @Override
    public EncapsulatedMatrix apply(EncapsulatedMatrix input) {
        double[][] data = input.getGridCopy();
        for (int i = 0; i < data.length; i++)
            for (int o = 0; o < data[i].length; o++)
                data[i][o] *= scaleFactor;
        return new EncapsulatedMatrix(data);
    }
}

