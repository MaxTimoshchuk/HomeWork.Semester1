package semester1.practice8.Task2BankingHierarchy;

public class SavingsAccount extends BankAccount {
    private double interestRate;
    private double minBalance;

    public SavingsAccount(String iban, String ownerName, double initialBalance, double interestRate, double minBalance) {
        super(iban, ownerName, initialBalance);
        this.interestRate = interestRate;
        this.minBalance = minBalance;
    }
    @Override
    public boolean withdraw(double amount) {
        if (balance - amount >= minBalance) {
            return super.withdraw(amount);
        }
        System.out.println("ВІДМОВА (порушення незнижуваного залишку " + minBalance + " грн)");
        return false;
    }
    public void applyInterest() {
        double interest = balance * (interestRate / 100.0);
        deposit(interest);
    }
    @Override
    public String toString() {
        return "SavingsAccount{" + super.toString() + ", Ставка: " + interestRate
                + "%, Мін.залишок: " + minBalance + " грн}";
    }
}
