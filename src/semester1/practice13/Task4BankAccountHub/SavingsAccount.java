package semester1.practice13.Task4BankAccountHub;

public class SavingsAccount extends Account {
    private static final double MIN_BALANCE = 1000.0;

    public SavingsAccount(String iban, String owner, double initialBalance) {
        super(iban, owner, initialBalance);
    }

    @Override
    public boolean withdraw(double amount) {
        if (amount > 0 && balance - amount >= MIN_BALANCE) {
            balance -= amount;
            return true;
        }
        return false;
    }

    @Override
    public String getAccountType() { return "Savings"; }
}

