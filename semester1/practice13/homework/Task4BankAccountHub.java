package semester1.practice13.homework;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;

abstract class Account {
    private final String iban;
    private final String owner;
    protected double balance;

    public Account(String iban, String owner, double initialBalance) {
        if (initialBalance < 0) {
            throw new IllegalArgumentException("Початковий баланс не може бути від'ємним");
        }
        this.iban = Objects.requireNonNull(iban);
        this.owner = Objects.requireNonNull(owner);
        this.balance = initialBalance;
    }

    public String getIban() { return iban; }
    public String getOwner() { return owner; }
    public double getBalance() { return balance; }

    public boolean deposit(double amount) {
        if (amount <= 0) return false;
        balance += amount;
        return true;
    }

    public abstract boolean withdraw(double amount);
    public abstract String getAccountType();
}

class StandardAccount extends Account {
    public StandardAccount(String iban, String owner, double initialBalance) { super(iban, owner, initialBalance); }

    @Override
    public boolean withdraw(double amount) {
        double total = amount * 1.01;
        if (amount <= 0 || balance < total) return false;
        balance -= total;
        return true;
    }

    @Override
    public String getAccountType() { return "Standard"; }
}

class SavingsAccount extends Account {
    public SavingsAccount(String iban, String owner, double initialBalance) { super(iban, owner, initialBalance); }

    @Override
    public boolean withdraw(double amount) {
        if (amount <= 0 || balance - amount < 1000.0) return false;
        balance -= amount;
        return true;
    }

    @Override
    public String getAccountType() { return "Savings"; }
}

class Bank {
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
        if (from == null || to == null || fromIban.equals(toIban) || amount <= 0) return false;
        double previousBalance = from.getBalance();
        if (!from.withdraw(amount)) return false;
        if (!to.deposit(amount)) {
            from.balance = previousBalance;
            return false;
        }
        txCountByIban.merge(fromIban, 1, Integer::sum);
        txCountByIban.merge(toIban, 1, Integer::sum);
        return true;
    }

    public int closeZeroBalanceAccounts() {
        Iterator<Map.Entry<String, Account>> it = accounts.entrySet().iterator();
        int removed = 0;
        while (it.hasNext()) {
            Map.Entry<String, Account> entry = it.next();
            if (entry.getValue().getBalance() == 0.0) {
                txCountByIban.remove(entry.getKey());
                it.remove();
                removed++;
            }
        }
        return removed;
    }

    public HashMap<String, Double> getBalanceByOwner() {
        HashMap<String, Double> balances = new HashMap<>();
        for (Account acc : accounts.values()) {
            balances.merge(acc.getOwner(), acc.getBalance(), Double::sum);
        }
        return balances;
    }

    public HashMap<String, Integer> getTxCountsCopy() { return new HashMap<>(txCountByIban); }

    public void printAccounts() {
        for (Account acc : accounts.values()) {
            System.out.printf(Locale.US, "  %s (%s, %s): %.2f грн, операцій: %d%n",
                    acc.getIban(), acc.getAccountType(), acc.getOwner(), acc.getBalance(), txCountByIban.get(acc.getIban()));
        }
    }
}

public class Task4BankAccountHub {
    public static void main(String[] args) {
        Bank bank = new Bank();
        bank.openAccount(new StandardAccount("UA-01", "Ірина", 5050));
        bank.openAccount(new SavingsAccount("UA-02", "Ірина", 3000));
        bank.openAccount(new StandardAccount("UA-03", "Богдан", 2000));
        bank.openAccount(new StandardAccount("UA-04", "Олег", 0));

        boolean first = bank.transfer("UA-01", "UA-03", 1000);
        boolean second = bank.transfer("UA-02", "UA-03", 2500);
        boolean third = bank.transfer("UA-02", "UA-01", 1500);
        System.out.println("UA-01 -> UA-03 (1000): " + first);
        System.out.println("UA-02 -> UA-03 (2500): " + second);
        System.out.println("UA-02 -> UA-01 (1500): " + third);

        int closed = bank.closeZeroBalanceAccounts();
        System.out.println("Закрито порожніх рахунків: " + closed);
        bank.printAccounts();

        double total = 0;
        System.out.println("Баланс по власниках:");
        for (Map.Entry<String, Double> entry : bank.getBalanceByOwner().entrySet()) {
            System.out.printf(Locale.US, "  %s: %.2f грн%n", entry.getKey(), entry.getValue());
            total += entry.getValue();
        }
        System.out.printf(Locale.US, "Загальний фонд банку: %.2f грн%n", total);

        assert first && !second && third && closed == 1;
        assert Math.abs(total - 10040) < 1e-6;
        assert bank.getBalanceByOwner().get("Ірина") == 7040;
        assert bank.getTxCountsCopy().get("UA-01") == 2;
        assert bank.getTxCountsCopy().get("UA-02") == 1 && bank.getTxCountsCopy().get("UA-03") == 1;
    }
}
