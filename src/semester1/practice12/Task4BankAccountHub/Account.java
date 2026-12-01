package semester1.practice12.Task4BankAccountHub;

public abstract class Account implements Transactable {
    private final String iban;
    private final String owner;
    protected double balance;

    public Account(String iban, String owner, double initialBalance) {
        this.iban = iban;
        this.owner = owner;
        this.balance = initialBalance;
    }

    @Override
    public boolean deposit(double amount) {
        if (amount <= 0) return false;
        balance += amount;
        return true;
    }

    @Override
    public abstract boolean withdraw(double amount);

    @Override
    public abstract String getAccountType();

    public String getIban() { return iban; }
    public String getOwner() { return owner; }
    public double getBalance() { return balance; }
}