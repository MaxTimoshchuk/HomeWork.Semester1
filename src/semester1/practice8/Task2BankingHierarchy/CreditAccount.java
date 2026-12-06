package semester1.practice8.Task2BankingHierarchy;

public class CreditAccount extends BankAccount {
    private double creditLimit;
    private double feePercent;
    public CreditAccount(String iban, String ownerName, double initialBalance,
                         double creditLimit, double feePercent) {
        super(iban, ownerName, initialBalance);
        this.creditLimit = creditLimit;
        this.feePercent = feePercent;
    }
    @Override
    public boolean withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("ВІДМОВА (некоректна сума)");
            return false;
        }
        if (balance >= amount) {
            return super.withdraw(amount);
        }
        double borrowed = amount - Math.max(0.0, balance);
        double fee = borrowed * (feePercent / 100.0);
        double newBalance = balance - amount - fee;

        if (newBalance < -creditLimit) {
            System.out.println("ВІДМОВА (перевищено кредитний ліміт)");
            return false;
        }
        balance = newBalance;
        return true;
    }
    public double getCurrentDebt() {
        return balance < 0 ? Math.abs(balance) : 0.0;
    }
    @Override
    public String toString() {
        return "CreditAccount{" + super.toString() + ", Ліміт: " + creditLimit
                + " грн, Борг: " + getCurrentDebt() + " грн}";
    }
}