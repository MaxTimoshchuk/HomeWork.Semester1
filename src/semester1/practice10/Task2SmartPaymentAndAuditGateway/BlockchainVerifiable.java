package semester1.practice10.Task2SmartPaymentAndAuditGateway;

interface BlockchainVerifiable {
    String getTxHash();
    int getConfirmations();
    default boolean isFinalized() {
        return getConfirmations() >= 12;
    }
}
