package semester1.practice12.Task4BankAccountHub;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
public class Bank {
    private final HashMap<String, Account> accounts = new HashMap<>();
    private final HashMap<String, Integer> txCountByIban = new HashMap<>();

    public boolean openAccount(Account acc) {
        if (acc == null || accounts.containsKey(acc.getIban())) return false;
        accounts.put(acc.getIban(), acc);
        txCountByIban.put(acc.getIban(), 0);
        return true;
    }

    public boolean transfer(String fromIban, String toIban, double amount) {
        Account from = accounts.get(fromIban);
        Account to = accounts.get(toIban);
        if (from == null || to == null || fromIban.equals(toIban)) return false;
        if (from.withdraw(amount)) {
            to.deposit(amount);
            txCountByIban.put(fromIban, txCountByIban.getOrDefault(fromIban, 0) + 1);
            txCountByIban.put(toIban, txCountByIban.getOrDefault(toIban, 0) + 1);
            return true;
        }
        return false;
    }

    public int closeZeroBalanceAccounts() {
        int closed = 0;
        Iterator<Map.Entry<String, Account>> it = accounts.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, Account> e = it.next();
            if (e.getValue().getBalance() == 0.0) {
                txCountByIban.remove(e.getKey());
                it.remove();
                closed++;
            }
        }
        return closed;
    }

    public HashMap<String, Double> getBalanceByOwner() {
        HashMap<String, Double> result = new HashMap<>();
        for (Account a : accounts.values()) {
            result.put(a.getOwner(), result.getOrDefault(a.getOwner(), 0.0) + a.getBalance());
        }
        return result;
    }

    public HashMap<String, Integer> getTxCountsCopy() {
        return new HashMap<>(txCountByIban);
    }

    public Account getAccount(String iban) {
        return accounts.get(iban);
    }
}