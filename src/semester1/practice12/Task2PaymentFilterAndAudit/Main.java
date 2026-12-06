package semester1.practice12.Task2PaymentFilterAndAudit;

import java.util.ArrayList;
import java.util.HashSet;

public class Main {
    public static void main(String[] args) {
        HashSet<String> blocked = new HashSet<>();
        blocked.add("ScamShop");
        blocked.add("FakeStore");

        PaymentProcessor processor = new PaymentProcessor(blocked, 20000.0);
        processor.addPayment(new CardPayment("P-01", "Rozetka", 4000.0));
        processor.addPayment(new TransferPayment("P-02", "Comfy", 10000.0));
        processor.addPayment(new CardPayment("P-01", "Rozetka", 4000.0)); // повторно надісланий
        processor.addPayment(new TransferPayment("P-03", "ScamShop", 5000.0));
        processor.addPayment(new CardPayment("P-04", "LuxWatch", 25000.0));
        processor.addPayment(new CardPayment("P-05", "Rozetka", 2000.0));
        processor.addPayment(new TransferPayment("P-06", "Allo", 5000.0));

        int incoming = processor.getPaymentsCopy().size();

        System.out.println("================ ️ БАНКІВСЬКИЙ ПЛАТІЖНИЙ ФІЛЬТР  ================");
        HashSet<String> blockedCopy = processor.getBlockedShopsCopy();
        System.out.println("Чорний список магазинів [" + blockedCopy.size() + "]: " + blockedCopy);
        System.out.println("Ліміт одного платежу: " + Format.num(processor.getMaxLimit()) + " грн | Вхідних платежів: " + incoming);

        System.out.println();
        System.out.println("--- Очищення черги через Iterator.remove() ---");
        int removed = processor.cleanPayments();

        ArrayList<Payment> approved = processor.getPaymentsCopy();
        System.out.println();
        System.out.println("--- Схвалені платежі (залишилось " + approved.size() + ") ---");
        for (Payment p : approved) {
            System.out.println(p.getId() + " | " + Format.padRight(p.getShopName(), 7) + " | Сума: " + Format.padLeft(Format.num(p.getAmount()), 8) + " | Комісія: " + Format.padLeft(Format.num(p.calculateFee()), 6) + " | Нетто: " + Format.padLeft(Format.num(p.getNetAmount()), 8) + " грн");
        }

        double gross = processor.getTotalGross();
        double fees = processor.getTotalFees();
        HashSet<String> shops = processor.getApprovedShops();

        System.out.println();
        System.out.println("--- Фінансовий підсумок ---");
        System.out.println("Видалено платежів: " + removed + " | Схвалено: " + approved.size());
        System.out.println("Загальна сума (брутто): " + Format.num(gross) + " грн");
        System.out.println("Загальна комісія:       " + Format.num(fees) + " грн");
        System.out.println("Чиста сума (нетто):     " + Format.num(gross - fees) + " грн");
        System.out.println("Унікальні магазини [" + shops.size() + "]: " + shops);
        System.out.println("====================================================================");
    }
}
