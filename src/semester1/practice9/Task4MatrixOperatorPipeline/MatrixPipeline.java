package semester1.practice9.Task4MatrixOperatorPipeline;

public class MatrixPipeline {
    private static final int MAX_STAGES = 10;

    private final String pipelineName;
    private final AbstractMatrixOperator[] stages = new AbstractMatrixOperator[MAX_STAGES];
    private int stageCount;

    public MatrixPipeline(String pipelineName) {
        this.pipelineName = pipelineName;
    }

    public String getPipelineName() { return pipelineName; }

    public void addStage(AbstractMatrixOperator op) {
        if (op == null) {
            System.out.println("ПОПЕРЕДЖЕННЯ: оператор не може бути null");
            return;
        }
        if (stageCount >= stages.length) {
            System.out.println("ПОПЕРЕДЖЕННЯ: конвеєр заповнений (максимум " + MAX_STAGES + " етапів)");
            return;
        }
        stages[stageCount++] = op;
    }

    public EncapsulatedMatrix runPipeline(EncapsulatedMatrix initial) {
        EncapsulatedMatrix current = initial;
        for (int i = 0; i < stageCount; i++) {
            AbstractMatrixOperator op = stages[i];
            boolean ok = current != null && op.isApplicable(current);
            System.out.println("---> Етап " + (i + 1) + ": Оператор '" + op.getOperatorName() + "' " + (ok ? "виконано успішно:" : "пропущено (не застосовний):"));
            current = op.executeSafely(current);
            System.out.println(current);
        }
        return current;
    }
}
