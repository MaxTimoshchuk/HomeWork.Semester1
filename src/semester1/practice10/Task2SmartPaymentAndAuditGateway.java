package semester1.practice10;

interface CashbackCapable {
    double MAX_CASHBACK_UAH = 500.0;
    double getCashbackRate();
    default double calculateCashback(double baseAmount) {
        if (baseAmount <= 0) return 0.0;
        return Math.min(MAX_CASHBACK_UAH, baseAmount * getCashbackRate());
    }
}
interface Refundable {
    boolean requestRefund(String reason);
    boolean isRefunded();
}
interface BlockchainVerifiable {
    String getTxHash();
    int getConfirmations();
    default boolean isFinalized() {
        return getConfirmations() >= 12;
    }
}
abstract class AbstractPaymentTransaction {
    private final String txId;
    private final double baseAmountUah;
    private boolean processed;
    public AbstractPaymentTransaction(String txId, double baseAmountUah) {
        this.txId = txId;
        this.baseAmountUah = baseAmountUah;
        this.processed = false;
    }
    public String getTxId() {
        return txId;
    }
    public double getBaseAmountUah() {
        return baseAmountUah;
    }
    public boolean isProcessed() {
        return processed;
    }
    public abstract double calculateFee();
    public abstract String getPaymentChannel();
    public final boolean process() {
        if (baseAmountUah <= 0 || processed) {
            return false;
        }
        this.processed = true;
        return true;
    }
    public final double getTotalCharged() {
        return baseAmountUah + calculateFee();
    }
}
class PremiumCardPayment extends AbstractPaymentTransaction implements CashbackCapable, Refundable {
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
class CryptoUsdtPayment extends AbstractPaymentTransaction implements CashbackCapable, BlockchainVerifiable {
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
final class TaxTreasuryPayment extends AbstractPaymentTransaction implements Refundable {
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
public class Task2SmartPaymentAndAuditGateway {
    public static void main(String[] args) {
        AbstractPaymentTransaction[] ledger = new AbstractPaymentTransaction[] {
                new PremiumCardPayment("TX-101", 20000.0, "**** 8888", 0.03),
                new CryptoUsdtPayment("TX-102", 8500.0, "0x9f8a3c2b1e4d", 18),
                new TaxTreasuryPayment("TX-103", 5000.0, "38291045")
        };

        System.out.println("================ ПРОЦЕСИНГОВИЙ ЦЕНТР FINTECH (POLYMORPHISM & INTERFACES) ================");
        System.out.println("[1. ПРОВЕДЕННЯ ПАКЕТУ ТРАНЗАКЦІЙ (final process())]:");

        double totalVolume = 0.0;
        double totalFees = 0.0;
        double totalCashback = 0.0;

        for (AbstractPaymentTransaction tx : ledger) {
            boolean success = tx.process();
            if (success) {
                totalVolume += tx.getBaseAmountUah();
                totalFees += tx.calculateFee();
                System.out.println("   [" + tx.getTxId() + " | " + tx.getPaymentChannel() + "] Сума: " + tx.getBaseAmountUah() + " грн | Комісія: " + tx.calculateFee() + " грн | Всього: " + tx.getTotalCharged() + " грн");
            }
        }

        System.out.println("[2. АВТОМАТИЧНИЙ АУДИТ МОЖЛИВОСТЕЙ (Pattern Matching instanceof)]:");
        for (AbstractPaymentTransaction tx : ledger) {
            if (tx instanceof CashbackCapable c) {
                double cb = c.calculateCashback(tx.getBaseAmountUah());
                totalCashback += cb;
                double calcCb = tx.getBaseAmountUah() * c.getCashbackRate();
                if (calcCb > CashbackCapable.MAX_CASHBACK_UAH) {
                    System.out.println("   [CashbackCapable] " + tx.getTxId() + ": розрахунковий " + (c.getCashbackRate() * 100) + "% = " + calcCb + " грн -> нараховано " + cb + " грн (Ліміт MAX_CASHBACK_UAH!)");
                } else {
                    System.out.println("   [CashbackCapable] " + tx.getTxId() + ": нараховано " + (c.getCashbackRate() * 100) + "% крипто-бонусу = " + cb + " грн");
                }
            }

            if (tx instanceof BlockchainVerifiable b) {
                System.out.println("  [BlockchainVerifiable] " + tx.getTxId() + ": Hash=" + b.getTxHash() + ", Підтверджень=" + b.getConfirmations() + " (Finalized: " + b.isFinalized() + ")");
            }

            if (tx instanceof Refundable r) {
                if (tx.getTxId().equals("TX-101")) {
                    boolean refunded = r.requestRefund("Подвійне списання");
                    if (refunded) {
                        System.out.println("   [Refundable] Спроба повернення " + tx.getTxId() + " ('Подвійне списання'): УСПІШНО ПОВЕРНЕНО!");
                    }
                }
            }
        }

        System.out.println("[ПІДСУМКОВИЙ ЗВІТ ШЛЮЗУ]:");
        System.out.println("Сумарний базовий оборот:  " + totalVolume + " грн");
        System.out.println("Сумарна комісія шлюзу:      " + totalFees + " грн");
        System.out.println("Сумарний виплачений кешбек: " + totalCashback + " грн");
        System.out.println("=========================================================================================");
    }
}