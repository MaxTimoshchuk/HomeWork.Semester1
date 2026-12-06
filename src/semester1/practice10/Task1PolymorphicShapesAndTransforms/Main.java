package semester1.practice10.Task1PolymorphicShapesAndTransforms;

public class Main {public class CircleShape extends AbstractShape2D implements Scalable2D {
    private double radius;

    public CircleShape(String name, double centerX, double centerY, double radius) {
        super(name, centerX, centerY);
        if (radius <= 0) {
            throw new IllegalArgumentException("Радіус має бути > 0");
        }
        this.radius = radius;
    }

    @Override
    public double getArea() { return Math.PI * radius * radius; }

    @Override
    public double getPerimeter() { return 2 * Math.PI * radius; }

    @Override
    public void scale(double factor) {
        if (factor < MIN_SCALE_FACTOR) {
            factor = MIN_SCALE_FACTOR;
        }
        radius *= factor;
        System.out.printf("   [Scalable2D] '%s' масштабовано в %.1f разів (новий r=%.2f)%n",
                getName(), factor, radius);
    }

    @Override
    public String toString() {
        return String.format("%s, r=%.2f | %s", super.toString(), radius, metrics());
    }
}
}
