package semester1.practice13.Task1StudentGradeBook;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Main {
    static void main(String[] args) {
        StudentGradeBook book = new StudentGradeBook("Маким Тимощук");

        System.out.println("================ ЕЛЕКТРОННИЙ ЖУРНАЛ СТУДЕНТА ================");
        System.out.println("Студент: " + book.getStudentName());

        book.setGrade("Java", 95);
        book.setGrade("Алгоритми", 82);
        book.setGrade("Вища математика", 54);
        book.setGrade("Бази даних", 89);
        book.setGrade("Фізика", 48);

        if (!book.setGrade("Java", 120)) {
            System.out.println("   Відхилено некоректну оцінку: Java -> 120");
        }

        System.out.println();
        System.out.println("--- Стан до відсіву (" + book.getGradesCopy().size() + " предметів) ---");
        System.out.println("  • Середній бал: "+ book.getAverageGrade());
        String best = book.getBestSubject();
        System.out.println("  • Найкращий предмет: " + best + " (" + book.getGrade(best) + ")");
        System.out.println("  • Оцінка з \"Англійська\" (getOrDefault): " + book.getGrade("Англійська"));

        List<String> failing = new ArrayList<>();
        for (Map.Entry<String, Integer> e : book.getGradesCopy().entrySet()) {
            if (e.getValue() < 60) {
                failing.add(e.getKey());
            }
        }
        Collections.sort(failing);

        System.out.println();
        System.out.println("--- Очищення нескладених предметів (< 60) через Iterator ---");
        int removed = book.removeFailingSubjects(60);
        System.out.println("    Видалено предметів: " + removed + " (" + String.join(", ", failing) + ")");
        System.out.println("    Залишилось предметів: " + book.getGradesCopy().size());
        System.out.printf(" Новий середній бал:   %.2f%n", book.getAverageGrade());

        System.out.println();
        System.out.println("--- Перевірка захисної копії ---");
        HashMap<String, Integer> copy = book.getGradesCopy();
        copy.clear();
        int inBook = book.getGradesCopy().size();
        System.out.println("  Розмір copy після clear(): " + copy.size()
                + " | Розмір у журналі: " + inBook + (inBook == 3 ? " + " : " - "));
        System.out.println("================================================================");
    }
}
