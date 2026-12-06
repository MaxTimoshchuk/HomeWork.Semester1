package semester1.practice8.Task1GeometryInheritance;

public class Main {

        static void main(String[] args) {
        Circle circle = new Circle(5.0);
        Cylinder cylinder = new Cylinder(5.0, 10.0);
        Cone cone = new Cone(3.0, 4.0);

        System.out.println("================ ГЕОМЕТРІЯ ТІЛ ОБЕРТАННЯ ================");
        System.out.println("Базове коло:");
        System.out.println(circle);
        System.out.println("Циліндр (успадковано від Circle):");
        System.out.println(cylinder);
        System.out.println("Конус (успадковано від Circle):");
        System.out.println(cone);
        System.out.println("=========================================================");
    }
}