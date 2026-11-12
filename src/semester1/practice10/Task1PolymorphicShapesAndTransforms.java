package semester1.practice10;

interface Scalable2D {
    double MIN_SCALE_FACTOR = 0.1;
    void scale(double factor);
}
interface Rotatable2D {
    void rotate(double deltaDegrees);
    double getRotationAngle();
}
abstract class AbstractShape2D {
    private final String name;
    private double centerX;
    private double centerY;
    public AbstractShape2D(String name, double centerX, double centerY) {
        this.name = name;
        this.centerX = centerX;
        this.centerY = centerY;
    }
    public String getName() {
        return name;
    }
    public double getCenterX() {
        return centerX;
    }
    public double getCenterY() {
        return centerY;
    }
    public abstract double getArea();
    public abstract double getPerimeter();
    public final double getIsoperimetricQuotient() {
        double p = getPerimeter();
        if (p <= 0) return 0.0;
        return (4.0 * Math.PI * getArea()) / (p * p);
    }
    @Override
    public String toString() {
        return getClass().getSimpleName() + "['" + name + "', center=(" + centerX + "; " + centerY
                + ") | S=" + getArea()
                + ", P=" + getPerimeter()
                + ", Q=" + getIsoperimetricQuotient() + "]";
    }
}
class CircleShape extends AbstractShape2D implements Scalable2D {
    private double radius;
    public CircleShape(String name, double centerX, double centerY, double radius) {
        super(name, centerX, centerY);
        this.radius = radius > 0 ? radius : 1.0;
    }
    public double getRadius() {
        return radius;
    }
    @Override
    public double getArea() {
        return Math.PI * radius * radius;
    }
    @Override
    public double getPerimeter() {
        return 2.0 * Math.PI * radius;
    }
    @Override
    public void scale(double factor) {
        double effectiveFactor = Math.max(MIN_SCALE_FACTOR, factor);
        this.radius *= effectiveFactor;
    }
    @Override
    public String toString() {
        return "CircleShape['" + getName() + "', center=(" + getCenterX() + "; " + getCenterY()
                + "), r=" + radius
                + " | S=" + getArea()
                + ", P=" + getPerimeter()
                + ", Q=" + getIsoperimetricQuotient() + "]";
    }
}
class RectangleShape extends AbstractShape2D implements Scalable2D, Rotatable2D {
    private double width;
    private double height;
    private double rotationAngle;
    public RectangleShape(String name, double centerX, double centerY, double width, double height) {
        super(name, centerX, centerY);
        this.width = width > 0 ? width : 1.0;
        this.height = height > 0 ? height : 1.0;
        this.rotationAngle = 0.0;
    }
    @Override
    public double getArea() {
        return width * height;
    }
    @Override
    public double getPerimeter() {
        return 2.0 * (width + height);
    }
    @Override
    public void scale(double factor) {
        double effectiveFactor = Math.max(MIN_SCALE_FACTOR, factor);
        this.width *= effectiveFactor;
        this.height *= effectiveFactor;
    }
    @Override
    public void rotate(double deltaDegrees) {
        this.rotationAngle = (this.rotationAngle + deltaDegrees) % 360.0;
        if (this.rotationAngle < 0) {
            this.rotationAngle += 360.0;
        }
    }
    @Override
    public double getRotationAngle() {
        return rotationAngle;
    }
    @Override
    public String toString() {
        return "RectangleShape['" + getName() + "', center=(" + getCenterX() + "; " + getCenterY()
                + "), " + width + "x" + height
                + ", angle=" + rotationAngle + "°"
                + " | S=" + getArea()
                + ", P=" + getPerimeter()
                + ", Q=" + getIsoperimetricQuotient() + "]";
    }
}
final class ImmutableReferenceSquare extends AbstractShape2D {
    private final double side;
    public ImmutableReferenceSquare(String name, double centerX, double centerY, double side) {
        super(name, centerX, centerY);
        this.side = side > 0 ? side : 1.0;
    }
    public double getSide() {
        return side;
    }
    @Override
    public double getArea() {
        return side * side;
    }
    @Override
    public double getPerimeter() {
        return 4.0 * side;
    }
    @Override
    public String toString() {
        return "ImmutableReferenceSquare['" + getName() + "', center=(" + getCenterX() + "; " + getCenterY()
                + "), side=" + side
                + " | S=" + getArea()
                + ", P=" + getPerimeter()
                + ", Q=" + getIsoperimetricQuotient() + "]";
    }
}
public class Task1PolymorphicShapesAndTransforms {

    public static double calculateTotalArea(AbstractShape2D[] shapes) {
        double total = 0.0;
        if (shapes == null) return total;
        for (AbstractShape2D shape : shapes) {
            if (shape != null) {
                total += shape.getArea();
            }
        }
        return total;
    }
    public static void transformScene(AbstractShape2D[] shapes, double scaleFactor, double rotateDeg) {
        if (shapes == null) return;
        for (AbstractShape2D shape : shapes) {
            if (shape == null) continue;
            boolean scaled = false;
            boolean rotated = false;
            if (shape instanceof Scalable2D s) {
                s.scale(scaleFactor);
                scaled = true;
            }
            if (shape instanceof Rotatable2D r) {
                r.rotate(rotateDeg);
                rotated = true;
            }
            if (scaled || rotated) {
                if (scaled && rotated) {
                    System.out.println("   [Scalable2D & Rotatable2D] '" + shape.getName() + "' масштабовано в " + scaleFactor + " разів та повернуто на +" + rotateDeg + "°");
                } else if (scaled) {
                    System.out.println("   [Scalable2D] '" + shape.getName() + "' масштабовано в " + scaleFactor + " разів");
                } else {
                    System.out.println("   [Rotatable2D] '" + shape.getName() + "' повернуто на +" + rotateDeg + "°");
                }
            } else {
                System.out.println("   [Info] '" + shape.getName() + "' (final class) пропущено — не підтримує трансформації.");
            }
        }
    }
    public static void main(String[] args) {
        AbstractShape2D[] shapes = new AbstractShape2D[] {
                new CircleShape("Коло-Лінза", 0.0, 0.0, 5.0),
                new RectangleShape("Рамка-А", 2.0, 3.0, 4.0, 6.0),
                new ImmutableReferenceSquare("Еталон-Квадрат", 10.0, 10.0, 5.0)
        };
        System.out.println("================ ПОЛІМОРФНА ГЕОМЕТРІЯ ТА ІНТЕРФЕЙСИ ТРАНСФОРМАЦІЙ ================");
        System.out.println("[СТАН СЦЕНИ ДО ТРАНСФОРМАЦІЇ]:");
        for (int i = 0; i < shapes.length; i++) {
            System.out.println("  " + (i + 1) + ". " + shapes[i]);
        }
        System.out.println("Сумарна площа сцени: " + calculateTotalArea(shapes) + " кв.од.");
        System.out.println("-> Виконуємо пакетну трансформацію (scale x" + 2.0 + ", rotate +" + 45.0 + "°) через instanceof...");
        transformScene(shapes, 2.0, 45.0);
        System.out.println("[СТАН СЦЕНИ ПІСЛЯ ТРАНСФОРМАЦІЇ]:");
        for (int i = 0; i < shapes.length; i++) {
            System.out.println("  " + (i + 1) + ". " + shapes[i]);
        }
        System.out.println("Нова сумарна площа сцени: " + calculateTotalArea(shapes) + " кв.од.");
        System.out.println("==================================================================================");
    }
}