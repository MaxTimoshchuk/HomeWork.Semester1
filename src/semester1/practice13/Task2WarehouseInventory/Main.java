package semester1.practice13.Task2WarehouseInventory;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

public class Main {
    private static void sellAndPrint(Warehouse w, String sku, int qty) {
        int before = w.getStockCopy().getOrDefault(sku, 0);
        if (w.sell(sku, qty)) {
            System.out.println("  Продаж " + sku + " (-" + qty + " шт.)     -> залишок: "
                    + w.getStockCopy().get(sku));
        } else {
            System.out.println("  Відхилено продаж " + sku + " (" + qty
                    + " шт.) — на складі лише " + before + " шт.!");
        }
    }
    public static void main(String[] args) {
        Warehouse w = new Warehouse();
        w.addProduct(new Product("SKU-1", "Ноутбук ", 28000.0), 3);
        w.addProduct(new Product("SKU-2", "Мишка ", 1200.0), 5);
        w.addProduct(new Product("SKU-3", "Клавіатура ", 3500.0), 2);
        w.addProduct(new Product("SKU-4", "Кабель ", 250.0), 4);

        System.out.println("================  СКЛАД ТОВАРІВ (WAREHOUSE) ================");
        System.out.println("Початкова вартість складу " + (w.getStockCopy().size() + " позиції):" + w.getTotalInventoryValue())+ " грн");

        System.out.println();
        System.out.println("--- Операції руху товарів ---");
        w.restock("SKU-2", 3);
        System.out.println(" Поповнення SKU-2 (+3 шт.) -> залишок: " + w.getStockCopy().get("SKU-2"));
        sellAndPrint(w, "SKU-1", 1);
        sellAndPrint(w, "SKU-3", 2);
        sellAndPrint(w, "SKU-4", 10);
        sellAndPrint(w, "SKU-4", 4);

        List<String> zero = new ArrayList<>();
        for (Map.Entry<String, Integer> e : w.getStockCopy().entrySet()) {
            if (e.getValue() == 0) {
                zero.add(e.getKey());
            }
        }
        Collections.sort(zero);

        System.out.println();
        System.out.println("--- Очищення нульових залишків через Iterator ---");
        int removed = w.removeOutOfStock();
        System.out.println("   Видалено позицій із залишком 0: " + removed + " (" + String.join(", ", zero) + ")");

        Map<String, Integer> left = w.getStockCopy();
        System.out.println("  Активних позицій залишилось: " + left.size());

        List<String> skus = new ArrayList<>(left.keySet());
        Collections.sort(skus);
        for (String sku : skus) {
            Product p = w.getProduct(sku);
            int qty = left.get(sku);
            double sum = p.getPrice() * qty;
            System.out.println( sku + " (" + p.getName() + "): " + qty + " шт. x "
                    + p.getPrice() + " = " + sum + " грн");
        }
        System.out.println("  Підсумкова вартість складу: %.2f грн"+ w.getTotalInventoryValue());
        System.out.println("==============================================================");
    }
}
