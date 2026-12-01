package semester1.practice12.Task4BankAccountHub;

public interface Transactable {
    boolean deposit(double amount);

    boolean withdraw(double amount);

    String getAccountType();
}