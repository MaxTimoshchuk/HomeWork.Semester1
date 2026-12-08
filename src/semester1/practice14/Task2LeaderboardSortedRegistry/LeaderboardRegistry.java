package semester1.practice14.Task2LeaderboardSortedRegistry;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

public class LeaderboardRegistry {
    private final Map<String, Integer> playerScores = new HashMap<>();
    private final NavigableMap<Integer, String> rankedPlayers = new TreeMap<>(Collections.reverseOrder());

    public void registerOrUpdatePlayer(String nickname, int newScore) {
        if (nickname == null || nickname.isBlank()) {
            throw new IllegalArgumentException("Нікнейм не може бути null або порожнім");
        }
        Integer oldScore = playerScores.get(nickname);
        if (oldScore != null) {
            rankedPlayers.remove(oldScore);
        }
        playerScores.put(nickname, newScore);
        rankedPlayers.put(newScore, nickname);
    }
    public int getScore(String nickname) {
        return playerScores.getOrDefault(nickname, -1);
    }
    public int size() {
        return playerScores.size();
    }
    public void printTopPlayers(int limit) {
        int rank = 1;
        for (Map.Entry<Integer, String> e : rankedPlayers.entrySet()) {
            if (rank > limit) break;
            String nick = e.getValue();
            while (nick.length() < 10) {
                nick += " ";
            }
            System.out.println("    #" + rank + " | " + nick + " — " + e.getKey() + " балів");
            rank++;
        }
    }
    public List<String> getTopPlayers(int limit) {
        List<String> result = new ArrayList<>();
        for (Map.Entry<Integer, String> e : rankedPlayers.entrySet()) {
            if (result.size() >= limit) break;
            result.add(e.getValue() + "=" + e.getKey());
        }
        return result;
    }
    public Map<Integer, String> getPlayersInScoreRange(int maxScore, int minScore) {
        return new LinkedHashMap<>(rankedPlayers.subMap(maxScore, true, minScore, true));
    }

    public Map.Entry<Integer, String> firstEntry() {
        return rankedPlayers.firstEntry();
    }

    public Map.Entry<Integer, String> lastEntry() {
        return rankedPlayers.lastEntry();
    }

    public Map<String, Integer> getScoresSnapshot() {
        return new HashMap<>(playerScores);
    }
}
