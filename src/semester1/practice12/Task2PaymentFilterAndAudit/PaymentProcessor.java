package semester1.practice12.Task2PaymentFilterAndAudit;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

public class PaymentProcessor {
    private final ArrayList<Payment> payments = new ArrayList<>();
    private final HashSet<String> blockedShops;
    private final double maxLimit;

    public PaymentProcessor(HashSet<String> blockedShops, double maxLimit) {
        this.blockedShops = new HashSet<>(blockedShops);
        this.maxLimit = maxLimit;
    }

    public void addPayment(Payment p) {
        if (p != null) {
            payments.add(p);
        }
    }
    public HashSet<String> getBlockedShopsCopy() {
        return new HashSet<>(blockedShops);
    }
    public ArrayList<Payment> getPaymentsCopy() {
        return new ArrayList<>(payments);
    }
    public double getMaxLimit() {
        return maxLimit;
    }
    public int cleanPayments() {
        int removed = 0;
        HashSet<String> seenIds = new HashSet<>();
        Iterator<Payment> it = payments.iterator();

        while (it.hasNext()) {
            Payment p = it.next();
            String info = p.getId() + " | " + p.getShopName() + " (" + Format.num(p.getAmount()) + " грн) — видалено!";

            if (!seenIds.add(p.getId())) {
                System.out.println("   [ДУБЛІКАТ]      " + info);
                it.remove();
                removed++;
            } else if (blockedShops.contains(p.getShopName())) {
                System.out.println("   [ЧОРНИЙ СПИСОК] " + info);
                it.remove();
                removed++;
            } else if (p.getAmount() > maxLimit) {
                System.out.println("   [ПОНАД ЛІМІТ]   " + info);
                it.remove();
                removed++;
            }
        }
        return removed;
    }

    public double getTotalGross() {
        double sum = 0;
        for (Payment p : payments) {
            sum += p.getAmount();
        }
        return sum;
    }

    public double getTotalFees() {
        double sum = 0;
        for (Payment p : payments) {
            sum += p.calculateFee();
        }
        return sum;
    }

    public HashSet<String> getApprovedShops() {
        HashSet<String> shops = new HashSet<>();
        for (Payment p : payments) {
            shops.add(p.getShopName());
        }
        return shops;
    }
}
