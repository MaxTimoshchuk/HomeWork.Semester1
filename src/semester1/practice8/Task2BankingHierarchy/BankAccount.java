package semester1.practice8.Task2BankingHierarchy;

public class BankAccount {
    private String iban;
    private String ownerName;
    protected double balance;

    public BankAccount(String iban, String ownerName, double initialBalance) {
        this.iban = iban;
        this.ownerName = ownerName;
        this.balance = initialBalance < 0 ? 0.0 : initialBalance;
    }
    public String getIban() {
        return iban;
    }
    public String getOwnerName() {
        return ownerName;
    }
    public double getBalance() {
        return balance;
    }
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }
    public boolean withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            return true;
        }
        System.out.println("ВІДМОВА (недостатньо коштів або некоректна сума)");
        return false;
    }

    @Override
    public String toString() {
        return "Рахунок[" + iban + " | Власник: " + ownerName
                + " | Баланс: " + balance + " грн]";
    }
}