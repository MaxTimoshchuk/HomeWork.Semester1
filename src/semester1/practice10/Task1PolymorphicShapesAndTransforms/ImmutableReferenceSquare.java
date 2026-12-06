package semester1.practice10.Task1PolymorphicShapesAndTransforms;

public final class ImmutableReferenceSquare extends AbstractShape2D {
    private final double side;

    public ImmutableReferenceSquare(String name, double centerX, double centerY, double side) {
        super(name, centerX, centerY);
        if (side <= 0) {
            throw new IllegalArgumentException("Сторона має бути > 0");
        }
        this.side = side;
    }

    @Override
    public double getArea() { return side * side; }

    @Override
    public double getPerimeter() { return 4 * side; }

    @Override
    public String toString() {
        return String.format("%s, side=%.2f | %s", super.toString(), side, metrics());
    }
}