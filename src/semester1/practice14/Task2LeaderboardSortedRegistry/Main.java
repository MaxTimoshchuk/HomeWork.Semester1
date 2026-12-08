package semester1.practice14.Task2LeaderboardSortedRegistry;


import java.util.Collections;
import java.util.Map;
import java.util.TreeMap;

public class Main {
    public static void main(String[] args) {
        LeaderboardRegistry registry = new LeaderboardRegistry();

        System.out.println("================ РЕЙТИНГОВА ТАБЛИЦЯ ГРАВЦІВ (HASHMAP + TREEMAP) ================");
        System.out.println("[1. РЕЄСТРАЦІЯ 6 ГРАВЦІВ ТА ОНОВЛЕННЯ РАХУНКУ]:");
        registry.registerOrUpdatePlayer("HACKER", 1488);
        registry.registerOrUpdatePlayer("Vetezan", 67);
        registry.registerOrUpdatePlayer("Skolopendra", 6767);
        registry.registerOrUpdatePlayer("Duna", 3213);
        registry.registerOrUpdatePlayer("Maga", 6546);
        registry.registerOrUpdatePlayer("neyzer", 647);
        System.out.println("  Додано 6 гравців у HashMap (O(1)) та TreeMap з reverseOrder (O(log n)).");

        registry.registerOrUpdatePlayer("Xqc", 2220);
        System.out.println(" Оновлено рахунок гравця 'ByteNinja': 1820 -> 2220 (старий ключ 1820 видалено з TreeMap)");
        System.out.println("[2. МИТТЄВИЙ ПОШУК БАЛІВ ЗА НІКНЕЙМОМ (HASHMAP, O(1))]:");
        System.out.println("Бали гравця 'Maga':    " + registry.getScore("Maga"));
        System.out.println("Бали гравця 'Vetezan': " + registry.getScore("Vetezan") + " (гравця не знайдено)");

        System.out.println();
        System.out.println("[3. ВІДСОРТОВАНИЙ РЕЙТИНГ ТА НАВІГАЦІЯ (TREEMAP, O(log n))]:");
        System.out.println("  Повний рейтинг за спаданням (" + registry.size() + " гравців):");
        registry.printTopPlayers(registry.size());
        Map.Entry<Integer, String> first = registry.firstEntry();
        Map.Entry<Integer, String> last = registry.lastEntry();
        System.out.println("Лідер турніру (firstEntry):    " + first.getValue() + " (" + first.getKey() + ")");
        System.out.println("Останнє місце (lastEntry):     " + last.getValue() + " (" + last.getKey() + ")");
        System.out.println("ОП-3 гравців:                 " + registry.getTopPlayers(3));
        Map<Integer, String> range = registry.getPlayersInScoreRange(2300, 1800);
        System.out.println("Діапазон балів [2300 .. 1800] (subMap): " + range + " (" + range.size() + " гравці)");

        System.out.println();
        System.out.println("[4. ПЕРЕВІРКА NULL-КЛЮЧА В TREEMAP ТА ЗАХИСНОЇ КОПІЇ]:");
        try {
            TreeMap<Integer, String> treeMap = new TreeMap<>(Collections.reverseOrder());
            treeMap.put(null, "Test");
        } catch (NullPointerException e) {
            System.out.println("Спроба treeMap.put(null, \"Test\") перехоплена -> NullPointerException!");
        }

        System.out.println("Спроба злому через getScoresSnapshot().put(\"HACKER\", 99999)...");
        registry.getScoresSnapshot().put("HACKER", 99999);
        System.out.println("  Чи з'явився 'HACKER' у реєстрі? getScore(\"HACKER\") = " + registry.getScore("HACKER")
                + " | Реальний розмір реєстру: " + registry.size() + " (Захисна копія працює!)");
        System.out.println("================================================================================");
    }
}
