package semester1.practice8.Task1GeometryInheritance;

public class Cylinder extends Circle {
    private double height;

    public Cylinder(double radius, double height) {
        super(radius);
        setHeight(height);
    }
    public double getHeight() {
        return height;
    }
    public void setHeight(double height) {
        if (height <= 0) {
            System.out.println("Попередження: висота має бути додатною, встановлено 1.0");
            this.height = 1.0;
        } else {
            this.height = height;
        }
    }
    public double getVolume() {
        return super.getArea() * height;
    }
    public double getTotalSurfaceArea() {
        return 2 * super.getArea() + super.getCircumference() * height;
    }
    @Override
    public String toString() {
        return "Cylinder[base=" + super.toString() + ", h=" + height + ", V=" + getVolume() + ", TotalArea=" + getTotalSurfaceArea() + "]";
    }
}