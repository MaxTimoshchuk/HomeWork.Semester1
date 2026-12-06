package semester1.practice8.Task1GeometryInheritance;

public class Circle {
    private double radius;
    public Circle(double radius) {
        setRadius(radius);
    }
    public double getRadius() {
        return radius;
    }
    public void setRadius(double radius) {
        if (radius <= 0) {
            System.out.println("Попередження: радіус має бути додатним, встановлено 1.0");
            this.radius = 1.0;
        } else {
            this.radius = radius;
        }
    }
    public double getArea() {
        return Math.PI * radius * radius;
    }

    public double getCircumference() {
        return 2 * Math.PI * radius;
    }
    @Override
    public String toString() {
        return "Circle[r=" + radius + ", S=" + getArea() + ", C=" + getCircumference() + "]";
    }
}
