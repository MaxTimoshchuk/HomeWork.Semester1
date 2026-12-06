package semester1.practice10.Task1PolymorphicShapesAndTransforms;

public class RectangleShape extends AbstractShape2D implements Scalable2D, Rotatable2D {
    private double width;
    private double height;
    private double rotationAngle;

    public RectangleShape(String name, double centerX, double centerY, double width, double height) {
        super(name, centerX, centerY);
        if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException("Сторони мають бути > 0");
        }
        this.width = width;
        this.height = height;
        this.rotationAngle = 0.0;
    }

    @Override
    public double getArea() { return width * height; }

    @Override
    public double getPerimeter() { return 2 * (width + height); }

    @Override
    public void scale(double factor) {
        if (factor < MIN_SCALE_FACTOR) {
            factor = MIN_SCALE_FACTOR;
        }
        width *= factor;
        height *= factor;
        System.out.printf("   [Scalable2D] '%s' масштабовано в %.1f разів (%.2fx%.2f)%n",
                getName(), factor, width, height);
    }

    @Override
    public void rotate(double deltaDegrees) {
        rotationAngle = (rotationAngle + deltaDegrees) % 360.0;
        System.out.printf("   [Rotatable2D] '%s' повернуто на %+.1f° (поточний кут: %.1f°)%n",
                getName(), deltaDegrees, rotationAngle);
    }

    @Override
    public double getRotationAngle() { return rotationAngle; }

    @Override
    public String toString() {
        return String.format("%s, %.2fx%.2f, angle=%.1f° | %s",
                super.toString(), width, height, rotationAngle, metrics());
    }
}
