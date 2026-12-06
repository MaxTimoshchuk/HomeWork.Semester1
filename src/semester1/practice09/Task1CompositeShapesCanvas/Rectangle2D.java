package semester1.practice09.Task1CompositeShapesCanvas;

public class Rectangle2D extends AbstractShape2D {
    private double width;
    private double height;

    public Rectangle2D(String name, Point2D center, double width, double height) {
        super(name, center);
        if (width <= 0 || height <= 0) {
            System.out.println("Попередження: сторони мають бути додатними, встановлено 1.0 x 1.0");
            this.width = 1.0;
            this.height = 1.0;
        } else {
            this.width = width;
            this.height = height;
        }
    }
    @Override
    public double getArea() {
        return width * height;
    }
    @Override
    public double getPerimeter() {
        return 2 * (width + height);
    }
    @Override
    protected String getSizeInfo() {
        return width + "x" + height;
    }
}
