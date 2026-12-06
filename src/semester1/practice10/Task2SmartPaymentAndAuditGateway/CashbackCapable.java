package semester1.practice10.Task2SmartPaymentAndAuditGateway;

interface CashbackCapable {
    double MAX_CASHBACK_UAH = 500.0;
    double getCashbackRate();
    default double calculateCashback(double baseAmount) {
        if (baseAmount <= 0) return 0.0;
        return Math.min(MAX_CASHBACK_UAH, baseAmount * getCashbackRate());
    }
}