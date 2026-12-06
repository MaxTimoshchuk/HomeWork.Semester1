package semester1.practice10.Task2SmartPaymentAndAuditGateway;

import semester1.practice10.AbstractPaymentTransaction;
import semester1.practice10.BlockchainVerifiable;
import semester1.practice10.CashbackCapable;

class CryptoUsdtPayment extends AbstractPaymentTransaction implements semester1.practice10.CashbackCapable, semester1.practice10.BlockchainVerifiable {
    private final String txHash;
    private final int confirmations;
    public CryptoUsdtPayment(String txId, double baseAmountUah, String txHash, int confirmations) {
        super(txId, baseAmountUah);
        this.txHash = txHash;
        this.confirmations = confirmations;
    }
    @Override
    public double calculateFee() {
        return 40.0;
    }
    @Override
    public String getPaymentChannel() {
        return "USDT TRC-20";
    }
    @Override
    public double getCashbackRate() {
        return 0.01;
    }
    @Override
    public String getTxHash() {
        return txHash;
    }
    @Override
    public int getConfirmations() {
        return confirmations;
    }
}