package semester1.practice10.Task2SmartPaymentAndAuditGateway;

import semester1.practice10.AbstractPaymentTransaction;
import semester1.practice10.Refundable;

final class TaxTreasuryPayment extends AbstractPaymentTransaction implements semester1.practice10.Refundable {
    private final String taxCode;
    private boolean refunded;
    public TaxTreasuryPayment(String txId, double baseAmountUah, String taxCode) {
        super(txId, baseAmountUah);
        this.taxCode = taxCode;
        this.refunded = false;
    }
    @Override
    public double calculateFee() {
        return 0.0;
    }
    @Override
    public String getPaymentChannel() {
        return "ДержКазначейство (Код: " + taxCode + ")";
    }
    @Override
    public boolean requestRefund(String reason) {
        if (isProcessed() && !refunded) {
            this.refunded = true;
            return true;
        }
        return false;
    }
    @Override
    public boolean isRefunded() {
        return refunded;
    }
}