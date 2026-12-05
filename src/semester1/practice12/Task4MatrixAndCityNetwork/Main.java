package semester1.practice12.Task4MatrixAndCityNetwork;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        ArrayList<String> cities = new ArrayList<>(List.of("Київ", "Львів", "Одеса", "Дніпро"));
        int[][] distances = {
                {  0, 540, 480, 450},
                {540,   0, 790,   0},
                {480, 790,   0, 460},
                {450,   0, 460,   0}
        };
        HashSet<String> closed = new HashSet<>(Set.of("Одеса"));

        RouteDispatcher dispatcher = new RouteDispatcher(cities, distances, closed);

        System.out.println("================   ЛОГІСТИЧНИЙ ДИСПЕТЧЕР: МАТРИЦЯ ТА МЕРЕЖА   ================");
        System.out.println("--- 1. Аналіз мережі доріг (2D-масив -> HashSet) ---");
        HashSet<String> kyiv = dispatcher.getDirectNeighbors("Київ");
        HashSet<String> lviv = dispatcher.getDirectNeighbors("Львів");
        System.out.println("  Прямі сусіди міста Київ [" + kyiv.size() + "]:   " + kyiv);
        System.out.println("  Прямі сусіди міста Львів [" + lviv.size() + "]:  " + lviv);
        System.out.println("  Спільні сусіди Київ ∩ Львів:   " + dispatcher.getCommonNeighbors("Київ", "Львів"));
        System.out.println("  Тільки з Києва (Київ \\ Львів): " + dispatcher.getExclusiveNeighbors("Київ", "Львів"));
        System.out.println();

        dispatcher.addOrder(new TripOrder("ORD-1", "Київ", "Львів", new Train()));
        dispatcher.addOrder(new TripOrder("ORD-1", "Київ", "Львів", new Bus()));
        dispatcher.addOrder(new TripOrder("ORD-2", "Київ", "Одеса", new Bus()));
        dispatcher.addOrder(new TripOrder("ORD-3", "Львів", "Дніпро", new DeliveryTruck()));
        dispatcher.addOrder(new TripOrder("ORD-4", "Київ", "Дніпро", new DeliveryTruck()));

        System.out.println("--- 2. Фільтрація заявок через Iterator.remove() (Закриті міста: "
                + dispatcher.getClosedCities() + ") ---");
        int removed = dispatcher.filterInvalidOrders();
        System.out.println();

        dispatcher.printReport();
        System.out.println("Видалено заявок: " + removed + " | Схвалено: " + dispatcher.getOrdersCount());
        System.out.println("=================================================================================");
    }
}
