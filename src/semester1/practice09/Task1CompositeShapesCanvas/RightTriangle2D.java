package semester1.practice09.Task1CompositeShapesCanvas;

public class RightTriangle2D extends AbstractShape2D {
    private double legA;
    private double legB;

    public RightTriangle2D(String name, Point2D center, double legA, double legB) {
        super(name, center);
        if (legA <= 0 || legB <= 0) {
            System.out.println("Попередження: катети мають бути додатними, встановлено 1.0 і 1.0");
            this.legA = 1.0;
            this.legB = 1.0;
        } else {
            this.legA = legA;
            this.legB = legB;
        }
    }

    public double getHypotenuse() {
        return Math.sqrt(legA * legA + legB * legB);
    }

    @Override
    public double getArea() {
        return 0.5 * legA * legB;
    }

    @Override
    public double getPerimeter() {
        return legA + legB + getHypotenuse();
    }

    @Override
    protected String getSizeInfo() {
        return "a=" + legA + ", b=" + legB + ", c=" + getHypotenuse();
    }
}

