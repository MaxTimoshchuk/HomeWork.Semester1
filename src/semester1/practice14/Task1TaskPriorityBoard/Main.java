package semester1.practice14.Task1TaskPriorityBoard;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.Map;

public class Main {
    public static int removeCompletedTasks(EnumMap<Priority, ArrayList<String>> board) {
        int removed = 0;
        for (Map.Entry<Priority, ArrayList<String>> entry : board.entrySet()) {
            ArrayList<String> tasks = entry.getValue();
            Iterator<String> it = tasks.iterator();
            while (it.hasNext()) {
                String task = it.next();
                if (task.contains("[DONE]")) {
                    it.remove();
                    removed++;
                    System.out.println(TaskBoard.pad("[" + entry.getKey() + "]", 10) + " Видалено через Iterator.remove(): " + task);
                }
            }
        }
        return removed;
    }

    public static void main(String[] args) {
        TaskBoard board = new TaskBoard();

        board.addTask(Priority.LOW, "Оновити README проєкту");
        board.addTask(Priority.LOW, "Очистити старі логи [DONE]");
        board.addTask(Priority.MEDIUM, "Додати unit-тести для сервісу");
        board.addTask(Priority.MEDIUM, "Налаштувати GitHub Actions [DONE]");
        board.addTask(Priority.HIGH, "Оптимізувати SQL-запит");
        board.addTask(Priority.HIGH, "Виправити баг авторизації [DONE]");
        board.addTask(Priority.CRITICAL, "Усунути витік пам'яті на проді");
        board.addTask(Priority.CRITICAL, "Відновити резервну копію БД [DONE]");

        System.out.println("================ ДОШКА ПРІОРИТЕТІВ ЗАДАЧ (ENUMMAP + ITERATOR) ================");
        System.out.println("[1. ПОЧАТКОВИЙ СТАН ДОШКИ (ПОРЯДОК ENUM: LOW -> CRITICAL)]:");
        System.out.println("  Загальна кількість задач на дошці: " + board.getTotalCount());
        System.out.println("[2. ПЕРЕВІРКА ЗАБОРОНИ NULL-КЛЮЧА В ENUMMAP]:");
        System.out.println("   Спроба виконати board.put(null, ...):");
        try {
            board.getBoard().put(null, new ArrayList<>());
        } catch (NullPointerException e) {
            System.out.println(" Перехоплено NullPointerException! EnumMap не дозволяє null-ключі (індексація за enum.ordinal()).");
        }
        System.out.println("[3. БЕЗПЕЧНЕ ОЧИЩЕННЯ ВИКОНАНИХ ЗАДАЧ ([DONE]) ЧЕРЕЗ ITERATOR.REMOVE()]:");
        int removed = removeCompletedTasks(board.getBoard());
        System.out.println("  Всього очищено виконаних задач: " + removed);
        System.out.println("[4. АКТУАЛЬНИЙ СТАН ДОШКИ ПІСЛЯ ОЧИЩЕННЯ]:");
        System.out.println("  Залишилося активних задач: " + board.getTotalCount());
        System.out.println("===============================================================================");
    }
}
