package semester1.practice09.Task1CompositeShapesCanvas;

public class Circle2D extends AbstractShape2D {
    private double radius;

    public Circle2D(String name, Point2D center, double radius) {
        super(name, center);
        if (radius <= 0) {
            System.out.println("Попередження: радіус має бути додатним, встановлено 1.0");
            this.radius = 1.0;
        } else {
            this.radius = radius;
        }
    }
    @Override
    public double getArea() {
        return Math.PI * radius * radius;
    }
    @Override
    public double getPerimeter() {
        return 2 * Math.PI * radius;
    }
    @Override
    protected String getSizeInfo() {
        return "r=" + radius;
    }
}