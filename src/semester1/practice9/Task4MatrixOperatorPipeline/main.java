package semester1.practice9.Task4MatrixOperatorPipeline;

public class main {
    public static void main(String[] args) {
        System.out.println("================ КОНВЕЄР МАТРИЧНИХ ОПЕРАТОРІВ ================");
        double[][] source = {{1, 2}, {3, 4}
        };
        EncapsulatedMatrix x0 = new EncapsulatedMatrix(source);
        source[0][0] = 999;
        double[][] leaked = x0.getGridCopy();
        leaked[1][1] = -777;
        if (x0.getElement(0, 0) == 1 && x0.getElement(1, 1) == 4) {
            System.out.println("[Перевірка інкапсуляції: ПРОЙДЕНО — зовнішні зміни не впливають на матрицю]\n");
        } else {
            System.out.println("[Перевірка інкапсуляції: ПРОВАЛЕНО]\n");
        }
        System.out.println("[ВХІДНА МАТРИЦЯ X0 (" + x0.getSummary() + ")]:");
        System.out.print(x0.getTable());
        System.out.println();

        EncapsulatedMatrix b = new EncapsulatedMatrix(new double[][]{{1, 0},{1, 1}});
        MatrixPipeline pipeline = new MatrixPipeline("Головний конвеєр");
        pipeline.addStage(new ScaleMatrixOperator(2.0));
        pipeline.addStage(new TransposeMatrixOperator());
        pipeline.addStage(new DiagonalShiftOperator(3.0));
        pipeline.addStage(new MultiplyByMatrixOperator(b));

        pipeline.runPipeline(x0);

        System.out.println("==============================================================");
    }
}

