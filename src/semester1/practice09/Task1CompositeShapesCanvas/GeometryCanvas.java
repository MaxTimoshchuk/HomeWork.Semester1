package semester1.practice09.Task1CompositeShapesCanvas;

public class GeometryCanvas {
    private final String title;
    private final AbstractShape2D[] shapes;
    private int count;

    public GeometryCanvas(String title, int capacity) {
        this.title = title;
        this.shapes = new AbstractShape2D[capacity > 0 ? capacity : 5];
    }

    public boolean addShape(AbstractShape2D shape) {
        if (shape == null || count >= shapes.length) {
            return false;
        }
        shapes[count] = shape;
        count++;
        return true;
    }
    public double getTotalArea() {
        double sum = 0;
        for (int i = 0; i < count; i++) {
            sum += shapes[i].getArea();
        }
        return sum;
    }
    public double getTotalPerimeter() {
        double sum = 0;
        for (int i = 0; i < count; i++) {
            sum += shapes[i].getPerimeter();
        }
        return sum;
    }
    public AbstractShape2D findLargestShape() {
        AbstractShape2D largest = null;
        for (int i = 0; i < count; i++) {
            if (largest == null || shapes[i].getArea() > largest.getArea()) {
                largest = shapes[i];
            }
        }
        return largest;
    }
    public void moveAllShapes(double dx, double dy) {
        for (int i = 0; i < count; i++) {
            shapes[i].moveBy(dx, dy);
        }
    }
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Полотно: '").append(title).append("' (Фігур: ").append(count).append("/").append(shapes.length).append(")");
        for (int i = 0; i < count; i++) {
            sb.append("\n").append(i + 1).append(". ").append(shapes[i]);
        }
        return sb.toString();
    }
}
