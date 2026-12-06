package semester1.practice09.Task1CompositeShapesCanvas;

public abstract class AbstractShape2D {
    private final String name;
    private final Point2D anchorPoint;

    public AbstractShape2D(String name, Point2D anchorPoint) {
        this.name = name;
        this.anchorPoint = (anchorPoint != null) ? new Point2D(anchorPoint) : new Point2D(0, 0);
    }
    public String getName() {
        return name;
    }
    public Point2D getAnchorPoint() {
        return new Point2D(anchorPoint);
    }
    public void moveBy(double dx, double dy) {
        anchorPoint.translate(dx, dy);
    }
    public abstract double getArea();

    public abstract double getPerimeter();

    protected String getSizeInfo() {
        return "";
    }
    @Override
    public String toString() {
        String size = getSizeInfo().isEmpty() ? "" : ", " + getSizeInfo();
        return getClass().getSimpleName() + "[name='" + name + "', center=" + anchorPoint + size + " | S=" + getArea() + ", P=" + getPerimeter() + "]";
    }
}