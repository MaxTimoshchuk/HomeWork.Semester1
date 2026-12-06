package semester1.practice10.Task2SmartPaymentAndAuditGateway;

interface Refundable {
    boolean requestRefund(String reason);
    boolean isRefunded();
}
