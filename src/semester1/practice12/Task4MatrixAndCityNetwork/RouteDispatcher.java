package semester1.practice12.Task4MatrixAndCityNetwork;import java.util.ArrayList;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Locale;

public class RouteDispatcher {
    private final ArrayList<String> cities;
    private final int[][] distances;
    private final HashSet<String> closedCities;
    private final ArrayList<TripOrder> orders;

    public RouteDispatcher(ArrayList<String> cities, int[][] distances, HashSet<String> closedCities) {
        this.cities = new ArrayList<>(cities);
        this.distances = new int[distances.length][];
        for (int i = 0; i < distances.length; i++) {
            this.distances[i] = distances[i].clone();
        }
        this.closedCities = new HashSet<>(closedCities);
        this.orders = new ArrayList<>();
    }

    public void addOrder(TripOrder order) {
        orders.add(order);
    }

    public int getOrdersCount() {
        return orders.size();
    }

    public HashSet<String> getClosedCities() {
        return new HashSet<>(closedCities);
    }

    public int getDistance(String from, String to) {
        int i = cities.indexOf(from);
        int j = cities.indexOf(to);
        if (i >= 0 && j >= 0) {
            return distances[i][j];
        }
        return 0;
    }

    public HashSet<String> getDirectNeighbors(String city) {
        HashSet<String> result = new LinkedHashSet<>();
        int idx = cities.indexOf(city);
        if (idx < 0) return result;
        for (int o = 0; o < distances[idx].length; o++) {
            if (distances[idx][o] > 0) {
                result.add(cities.get(o));
            }
        }
        return result;
    }

    public HashSet<String> getCommonNeighbors(String cityA, String cityB) {
        HashSet<String> result = new LinkedHashSet<>(getDirectNeighbors(cityA));
        result.retainAll(getDirectNeighbors(cityB));
        return result;
    }

    public HashSet<String> getExclusiveNeighbors(String cityA, String cityB) {
        HashSet<String> result = new LinkedHashSet<>(getDirectNeighbors(cityA));
        result.removeAll(getDirectNeighbors(cityB));
        return result;
    }

    public int filterInvalidOrders() {
        HashSet<String> seenIds = new HashSet<>();
        int removed = 0;
        Iterator<TripOrder> it = orders.iterator();
        while (it.hasNext()) {
            TripOrder o = it.next();
            String route = o.getOrderId() + " (" + o.getFromCity() + " -> " + o.getToCity() + ")";

            if (!seenIds.add(o.getOrderId())) {
                System.out.println("  [ДУБЛІКАТ]       " + route + " — видалено!");
                it.remove();
                removed++;
            } else if (closedCities.contains(o.getFromCity()) || closedCities.contains(o.getToCity())) {
                System.out.println("  [МІСТО ЗАКРИТЕ]  " + route + " — видалено!");
                it.remove();
                removed++;
            } else if (getDistance(o.getFromCity(), o.getToCity()) <= 0) {
                System.out.println("  [НЕМАЄ ДОРОГИ]   " + route + " — видалено!");
                it.remove();
                removed++;
            }
        }
        return removed;
    }

    public void printReport() {
        System.out.println("--- 3. Схвалені рейси (залишилось " + orders.size() + ") ---");
        int totalDistance = 0;
        double totalCost = 0;
        for (TripOrder o : orders) {
            int d = getDistance(o.getFromCity(), o.getToCity());
            Transport t = o.getTransport();
            double time = t.calculateTimeHours(d);
            double cost = t.calculateCostUah(d);
            totalDistance += d;
            totalCost += cost;
            System.out.println(String.format(Locale.US,
                    "  %s | %-5s -> %-6s | %d км | %-13s | Час: %.2f год | Вартість: %.2f грн",
                    o.getOrderId(), o.getFromCity(), o.getToCity(), d, t.getName(), time, cost));
        }
        System.out.println();
        System.out.println("--- Підсумок ---");
        System.out.println(String.format("Загальна відстань: %d км | Загальна вартість перевезень: %.2f грн",
                totalDistance, totalCost));
    }
}
