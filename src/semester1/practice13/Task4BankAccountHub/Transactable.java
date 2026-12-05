package semester1.practice13.Task4BankAccountHub;

public interface Transactable {
    boolean deposit(double amount);

    boolean withdraw(double amount);

    String getAccountType();
}