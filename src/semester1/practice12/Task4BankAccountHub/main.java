package semester1.practice12.Task4BankAccountHub;
import java.util.HashMap;

public class main {

double money =0;
    public static void main(String[] args) {
        Bank bank = new Bank();
        bank.openAccount(new StandardAccount("UA-01", "Ірина", 5050.0));
        bank.openAccount(new SavingsAccount("UA-02", "Ірина", 3000.0));
        bank.openAccount(new StandardAccount("UA-03", "Богдан", 2000.0));
        bank.openAccount(new StandardAccount("UA-04", "Олег", 0.0));

        System.out.println("================ БАНКІВСЬКА СИСТЕМА (HASHMAP + ООП) ================");
        System.out.println("--- Виконання переказів ---");
        if (bank.transfer("UA-01", "UA-03", 1000.0)) {
            System.out.println("  Переказ UA-01 -> UA-03 на 1000.00 грн виконано (з комісією 1%: списано 1010.00)");
        } else {
            System.out.println("  Відхилено переказ UA-01 -> UA-03 на 1000.00 грн");
        }
        if (bank.transfer("UA-02", "UA-03", 2500.0)) {
            System.out.println("  Переказ UA-02 -> UA-03 на 2500.00 грн виконано");
        } else {
            System.out.println("  Відхилено переказ UA-02 -> UA-03 на 2500.00 грн (порушення мін. залишку 1000.00)");
        }
        if (bank.transfer("UA-02", "UA-01", 1500.0)) {
            System.out.println("  Переказ UA-02 -> UA-01 на 1500.00 грн виконано (Savings: комісія 0%)");
        } else {
            System.out.println("  Відхилено переказ UA-02 -> UA-01 на 1500.00 грн");
        }
        System.out.println("--- Закриття порожніх рахунків через Iterator ---");
        int closed = bank.closeZeroBalanceAccounts();
        System.out.println("  Закрито рахунків із балансом 0.00: " + closed + " (UA-04)");
        System.out.println("--- Активні рахунки та лічильники операцій ---");
        HashMap<String, Integer> counts = bank.getTxCountsCopy();
        String[] ibans = {"UA-01", "UA-02", "UA-03"};
        for (String iban : ibans) {
            Account a = bank.getAccount(iban);
            if (a != null) {
                System.out.println("  • " + iban + " [" + a.getAccountType() + " | " + a.getOwner() + "]: "
                        + a.getBalance() + " грн | Операцій: " + counts.getOrDefault(iban, 0));
            }
        }
        System.out.println("--- Сумарний капітал по власниках (HashMap) ---");
        HashMap<String, Double> byOwner = bank.getBalanceByOwner();
        String[] owners = {"Ірина", "Богдан"};
        double total = 0.0;
        for (String owner : owners) {
            double sum = byOwner.getOrDefault(owner, 0.0);
            total += sum;
            System.out.println("  * " + owner + ": " + sum + " грн");
        }
        System.out.println("  Загальний фонд банку: " + total + " грн");
        System.out.println("========================================================================");
    }
}