package semester1.practice14.Task1TaskPriorityBoard;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.Map;

public class TaskBoard {
    private final EnumMap<Priority, ArrayList<String>> board = new EnumMap<>(Priority.class);

    public void addTask(Priority priority, String task) {
        board.computeIfAbsent(priority, p -> new ArrayList<>()).add(task);
    }

    public int getTasksCount(Priority priority) {
        return board.getOrDefault(priority, new ArrayList<>()).size();
    }

    public int getTotalCount() {
        int total = 0;
        for (Priority p : board.keySet()) {
            total += getTasksCount(p);
        }
        return total;
    }

    public EnumMap<Priority, ArrayList<String>> getBoard() {
        return board;
    }

    public void print() {
        for (Map.Entry<Priority, ArrayList<String>> e : board.entrySet()) {
            System.out.println("  " + pad("[" + e.getKey() + "]", 10) + " ("
                    + e.getValue().size() + " шт.): " + e.getValue());
        }
    }

    static String pad(String text, int width) {
        StringBuilder sb = new StringBuilder(text);
        while (sb.length() < width) {
            sb.append(' ');
        }
        return sb.toString();
    }
}
