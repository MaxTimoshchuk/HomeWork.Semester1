package semester1.practice11;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

public class Task4ArrayListVsLinkedListPerformance {
    private static final int N = 20_000;
    public static void main(String[] args) {
        System.out.println("================ БЕНЧМАРК ТА РОБОТА ЗІ СПИСКАМИ ================");
        benchmarkInsertAtStart();
        benchmarkInsertInMiddle();
        demonstrateSorting();
        demonstrateSubList();
        System.out.println("================================================================");
    }
    private static void benchmarkInsertAtStart() {
        double arrayMs = measureInsertAtStart(new ArrayList<Integer>());
        double linkedMs = measureInsertAtStart(new LinkedList<Integer>());

        System.out.println("1. БЕНЧМАРК ВСТАВКИ У ПОЧАТОК СПИСКУ (на %,d елементів)"+ N);
        System.out.println("  - Час для ArrayList: "+ arrayMs);
        System.out.println("  - Час для LinkedList: "+ linkedMs);
        if (linkedMs < arrayMs){
            System.out.println("(Висновок: LinkedList суттєво виграє при частих вставках на початку).");
        } else System.out.println("   (Висновок: на цьому запуску ArrayList виявився швидшим - спробуйте збільшити N).");
    }
    private static void benchmarkInsertInMiddle() {
        double arrayMs = measureInsertInMiddle(new ArrayList<Integer>());
        double linkedMs = measureInsertInMiddle(new LinkedList<Integer>());
        System.out.println("   БЕНЧМАРК ВСТАВКИ В СЕРЕДИНУ СПИСКУ (на %,d елементів)"+ N);
        System.out.println("  - Час для ArrayList: " + arrayMs);
        System.out.println("  - Час для LinkedList:" + linkedMs);
        System.out.println("   (Обидві структури працюють за O(N): ArrayList зсуває елементи, " + "LinkedList проходить по вузлах до середини).");
    }
    private static double measureInsertAtStart(List<Integer> list) {
        long start = System.nanoTime();
        for (int i = 0; i < N; i++) {
            list.add(0, i);
        }
        long end = System.nanoTime();
        return (end - start) / 1_000_000.0;
    }
    private static double measureInsertInMiddle(List<Integer> list) {
        long start = System.nanoTime();
        for (int i = 0; i < N; i++) {
            list.add(list.size() / 2, i);
        }
        long end = System.nanoTime();
        return (end - start) / 1_000_000.0;
    }
    private static void demonstrateSorting() {
        List<Integer> numbers = new ArrayList<>(List.of(45, 12, 89, 3, 22, 67));
        System.out.println("2. СОРТУВАННЯ СПИСКУ:");
        System.out.println("   До сортування: " + numbers);
        Collections.sort(numbers);
        System.out.println("   Після сортування: " + numbers + "\n");
    }
    private static void demonstrateSubList() {
        List<Integer> numbers = new ArrayList<>(List.of(3, 12, 22, 45, 67, 89));
        System.out.println("3. РОБОТА З subList():");
        System.out.println("   Оригінальний список: " + numbers);
        List<Integer> sub = numbers.subList(1, 4);
        System.out.println("   Виділений subList (від індексу 1 до 4): " + sub);
        System.out.println("   Змінюємо елемент у subList на 999...");
        sub.set(0, 999);
        System.out.println("   Оновлений оригінальний список: " + numbers);
    }
}