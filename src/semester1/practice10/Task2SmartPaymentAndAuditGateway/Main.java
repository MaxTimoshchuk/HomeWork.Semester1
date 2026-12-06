package semester1.practice10.Task2SmartPaymentAndAuditGateway;

import semester1.practice10.AbstractPaymentTransaction;
import semester1.practice10.BlockchainVerifiable;
import semester1.practice10.CashbackCapable;
import semester1.practice10.CryptoUsdtPayment;
import semester1.practice10.PremiumCardPayment;
import semester1.practice10.Refundable;
import semester1.practice10.TaxTreasuryPayment;

public class Main {
    public static void main(String[] args) {
        AbstractPaymentTransaction[] ledger = new AbstractPaymentTransaction[] {
                new semester1.practice10.PremiumCardPayment("TX-101", 20000.0, "**** 8888", 0.03),
                new semester1.practice10.CryptoUsdtPayment("TX-102", 8500.0, "0x9f8a3c2b1e4d", 18),
                new semester1.practice10.TaxTreasuryPayment("TX-103", 5000.0, "38291045")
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
            if (tx instanceof semester1.practice10.CashbackCapable c) {
                double cb = c.calculateCashback(tx.getBaseAmountUah());
                totalCashback += cb;
                double calcCb = tx.getBaseAmountUah() * c.getCashbackRate();
                if (calcCb > semester1.practice10.CashbackCapable.MAX_CASHBACK_UAH) {
                    System.out.println("   [CashbackCapable] " + tx.getTxId() + ": розрахунковий " + (c.getCashbackRate() * 100) + "% = " + calcCb + " грн -> нараховано " + cb + " грн (Ліміт MAX_CASHBACK_UAH!)");
                } else {
                    System.out.println("   [CashbackCapable] " + tx.getTxId() + ": нараховано " + (c.getCashbackRate() * 100) + "% крипто-бонусу = " + cb + " грн");
                }
            }

            if (tx instanceof semester1.practice10.BlockchainVerifiable b) {
                System.out.println("  [BlockchainVerifiable] " + tx.getTxId() + ": Hash=" + b.getTxHash() + ", Підтверджень=" + b.getConfirmations() + " (Finalized: " + b.isFinalized() + ")");
            }

            if (tx instanceof semester1.practice10.Refundable r) {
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
