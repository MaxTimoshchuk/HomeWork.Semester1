package semester1.practice8.Task1GeometryInheritance;

public class Cone extends Circle {
    private double height;

    public Cone(double radius, double height) {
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
    public double getSlantHeight() {
        return Math.sqrt(getRadius() * getRadius() + height * height);
    }
    public double getVolume() {
        return super.getArea() * height / 3.0;
    }
    public double getTotalSurfaceArea() {
        return super.getArea() + Math.PI * getRadius() * getSlantHeight();
    }
    @Override
    public String toString() {
        return "Cone[base=" + super.toString() + ", h=" + height + ", l=" + getSlantHeight() + ", V=" + getVolume() + ", TotalArea=" + getTotalSurfaceArea() + "]";
    }
}