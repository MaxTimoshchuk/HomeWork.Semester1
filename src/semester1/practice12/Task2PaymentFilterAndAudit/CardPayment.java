package semester1.practice12.Task2PaymentFilterAndAudit;

public class CardPayment extends Payment {

    public CardPayment(String id, String shopName, double amount) {
        super(id, shopName, amount);
    }

    @Override
    public double calculateFee() {
        return getAmount() * 0.015;
    }
}