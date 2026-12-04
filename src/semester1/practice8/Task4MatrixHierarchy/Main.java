package semester1.practice8.Task4MatrixHierarchy;

public class Main {
    public static void main(String[] args) {
    System.out.println("================ ІЄРАРХІЯ МАТРИЦЬ ТА СЛАР ================");

    System.out.println("--- 1. Квадратна матриця 3x3 (SquareMatrix) ---");
    SquareMatrix sm = new SquareMatrix(new double[][]{
            {2, 1, 0},
            {1, 3, 1},
            {0, 1, 2}
    });
    System.out.println(sm);

    System.out.println();
    System.out.println("--- 2. Розв'язувач системи Крамера (CramerMatrixSolver 2x2) ---");
    CramerMatrixSolver solver2 = new CramerMatrixSolver(
            new double[][]{{2, 3}, {4, -1}},
            new double[]{8, 2});
    System.out.println(solver2);

    System.out.println();
    System.out.println("--- 3. Розв'язувач системи Крамера (CramerMatrixSolver 3x3) ---");
    CramerMatrixSolver solver3 = new CramerMatrixSolver(
            new double[][]{{1, 1, 1}, {0, 2, 5}, {2, 5, -1}},
            new double[]{6, -4, 27});
    System.out.println(solver3);

    System.out.println("==========================================================");
}
}
