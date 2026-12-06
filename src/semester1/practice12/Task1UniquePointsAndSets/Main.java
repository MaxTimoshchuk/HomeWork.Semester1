package semester1.practice12.Task1UniquePointsAndSets;
import java.util.ArrayList;
import java.util.HashSet;
public class Main {
     static void main(String[] args) {
        ArrayList<Point2D> rawA = new ArrayList<>();
        rawA.add(new Point2D(0, 0));
        rawA.add(new Point2D(3, 4));
        rawA.add(new Point2D(1, 2));
        rawA.add(new Point2D(3, 4));
        rawA.add(new Point2D(6, 8));
        rawA.add(new Point2D(5, 0));
        rawA.add(new Point2D(1, 2));

        ArrayList<Point2D> rawB = new ArrayList<>();
        rawB.add(new Point2D(3, 4));
        rawB.add(new Point2D(5, 0));
        rawB.add(new Point2D(2, 2));
        rawB.add(new Point2D(8, 6));
        rawB.add(new Point2D(2, 2));
        rawB.add(new Point2D(0, 10));

        HashSet<Point2D> setA = new HashSet<>(rawA);
        HashSet<Point2D> setB = new HashSet<>(rawB);

        System.out.println("================ 📡 ГЕОДЕЗИЧНИЙ РАДАР: HASHSET ТА ITERATOR 📡 ================");
        System.out.println("Сенсор A: отримано " + rawA.size() + " точок -> унікальних (HashSet): "
                + setA.size() + " " + setA);
        System.out.println("Сенсор B: отримано " + rawB.size() + " точок -> унікальних (HashSet): "
                + setB.size() + " " + setB);

        System.out.println();
        System.out.println("--- Операції над множинами (HashSet) ---");
        HashSet<Point2D> union = PointSetUtils.union(setA, setB);
        HashSet<Point2D> common = PointSetUtils.intersection(setA, setB);
        HashSet<Point2D> onlyA = PointSetUtils.difference(setA, setB);
        System.out.println("Об'єднання (A U B) [" + union.size() + "]:  " + union);
        System.out.println("Перетин (A ∩ B) [" + common.size() + "]:     " + common);
        System.out.println("Різниця (A \\ B) [" + onlyA.size() + "]:     " + onlyA);

        System.out.println();
        System.out.println("--- Фільтрація через Iterator (R_max = 7.0) ---");
        int removed = PointSetUtils.removeFarPoints(union, 7.0);
        System.out.println("Видалено точок поза радіусом: " + removed);
        System.out.println("Залишилось у зоні [" + union.size() + "]:   " + union);
        System.out.println("==============================================================================");
    }
}

