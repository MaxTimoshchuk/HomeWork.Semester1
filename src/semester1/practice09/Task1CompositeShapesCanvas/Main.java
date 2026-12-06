package semester1.practice09.Task1CompositeShapesCanvas;

    class Main{
        static void main(String[] args) {
            Point2D center = new Point2D(0, 0);
            Circle2D circle = new Circle2D("Коло-А", center, 5.0);
            center.translate(100, 100);

            Rectangle2D rectangle = new Rectangle2D("Плита-Б", new Point2D(10, 5), 4.0, 6.0);
            RightTriangle2D triangle = new RightTriangle2D("Клин-В", new Point2D(-3, 2), 3.0, 4.0);

            GeometryCanvas canvas = new GeometryCanvas("Інженерне креслення №1", 5);
            canvas.addShape(circle);
            canvas.addShape(rectangle);
            canvas.addShape(triangle);

            System.out.println("================ ГЕОМЕТРИЧНЕ ПОЛОТНО (КОМПОЗИЦІЯ + ABSTRACT) ================");
            System.out.println(canvas);
            System.out.println("-----------------------------------------------------------------------------");
            System.out.println("Сумарна площа креслення:    " + canvas.getTotalArea() + " кв.од.");
            System.out.println("Сумарний периметр:          " + canvas.getTotalPerimeter() + " од.");

            AbstractShape2D largest = canvas.findLargestShape();
            System.out.println("Найбільша фігура:" + largest.getName() + " (S = " + largest.getArea() + ")");
            System.out.println("-> Переміщуємо всі фігури полотна на вектор (+5.0; -2.0)...");
            canvas.moveAllShapes(5.0, -2.0);
            System.out.println("Новий центр 'Коло-А': " + circle.getAnchorPoint());
            System.out.println("=============================================================================");
}
}
