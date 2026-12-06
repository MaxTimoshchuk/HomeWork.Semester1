package semester1.practice09.Task1CompositeShapesCanvas;

public class Point2D {
    private double x;
    private double y;

    public Point2D(double x, double y) {
        this.x = x;
        this.y = y;
    }
    public Point2D(Point2D other) {
        this.x = other.x;
        this.y = other.y;
    }
    public double getX() {
        return x;
    }
    public double getY() {
        return y;
    }
    public void translate(double dx, double dy) {
        x += dx;
        y += dy;
    }
    public double distanceTo(Point2D other) {
        double dx = x - other.x;
        double dy = y - other.y;
        return Math.sqrt(dx * dx + dy * dy);
    }
    @Override
    public String toString() {
        return "(" + x + "; " + y + ")";
    }
}
