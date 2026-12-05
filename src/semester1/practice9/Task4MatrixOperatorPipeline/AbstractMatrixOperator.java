package semester1.practice9.Task4MatrixOperatorPipeline;

public abstract class AbstractMatrixOperator {
    private final String operatorName;

    public AbstractMatrixOperator(String operatorName) {
        this.operatorName = operatorName;
    }

    public String getOperatorName() { return operatorName; }

    public abstract boolean isApplicable(EncapsulatedMatrix input);

    public abstract EncapsulatedMatrix apply(EncapsulatedMatrix input);

    public final EncapsulatedMatrix executeSafely(EncapsulatedMatrix input) {
        if (input != null && isApplicable(input)) {
            return apply(input);
        }
        System.out.println("ПОПЕРЕДЖЕННЯ: оператор '" + operatorName + "' не застосовний до цієї матриці. Матрицю залишено без змін.");
        return input;
    }
}