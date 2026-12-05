package semester1.practice13.Task4BankAccountHub;

public class StandardAccount extends Account {

    public StandardAccount(String iban, String owner, double initialBalance) {
        super(iban, owner, initialBalance);
    }

    @Override
    public boolean withdraw(double amount) {
        double total = amount * 1.01;
        if (amount > 0 && balance >= total) {
            balance -= total;
            return true;
        }
        return false;
    }

    @Override
    public String getAccountType() { return "Standard"; }
}
