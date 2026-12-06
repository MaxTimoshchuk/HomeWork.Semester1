package semester1.practice10.Task2SmartPaymentAndAuditGateway;

abstract class AbstractPaymentTransaction {
    private final String txId;
    private final double baseAmountUah;
    private boolean processed;

    protected AbstractPaymentTransaction(String txId, double baseAmountUah) {
        this.txId = txId;
        this.baseAmountUah = baseAmountUah;
        this.processed = false;
    }

    public abstract double calculateFee();

    public abstract String getPaymentChannel();

    public final boolean process() {
        if (processed || baseAmountUah <= 0) {
            return false;
        }
        processed = true;
        return true;
    }

    public boolean isProcessed() {
        return processed;
    }

    public String getTxId() {
        return txId;
    }

    public double getBaseAmountUah() {
        return baseAmountUah;
    }

    public double getTotalCharged() {
        return baseAmountUah + calculateFee();
    }
}
