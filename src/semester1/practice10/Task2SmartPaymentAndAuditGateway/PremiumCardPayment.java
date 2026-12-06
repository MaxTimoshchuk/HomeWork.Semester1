package semester1.practice10.Task2SmartPaymentAndAuditGateway;

import semester1.practice10.AbstractPaymentTransaction;
import semester1.practice10.CashbackCapable;
import semester1.practice10.Refundable;

class PremiumCardPayment extends AbstractPaymentTransaction implements semester1.practice10.CashbackCapable, semester1.practice10.Refundable {
    private final String maskedPan;
    private final double cashbackRate;
    private boolean refunded;
    public PremiumCardPayment(String txId, double baseAmountUah, String maskedPan, double cashbackRate) {
        super(txId, baseAmountUah);
        this.maskedPan = maskedPan;
        this.cashbackRate = cashbackRate;
        this.refunded = false;
    }
    @Override
    public double calculateFee() {
        return getBaseAmountUah() * 0.01;
    }
    @Override
    public String getPaymentChannel() {
        return "Visa Infinite (" + maskedPan + ")";
    }
    @Override
    public double getCashbackRate() {
        return cashbackRate;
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