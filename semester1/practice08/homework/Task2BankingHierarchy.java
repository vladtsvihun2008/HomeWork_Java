package semester1.practice08.homework;

import java.util.Locale;

class BankAccount {
    private String iban;
    private String ownerName;
    protected double balance;

    public BankAccount(String iban, String ownerName, double initialBalance) {
        this.iban = iban;
        this.ownerName = ownerName;
        this.balance = Math.max(0.0, initialBalance);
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
        System.out.println("Відмова: недостатньо коштів на рахунку.");
        return false;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "%s (%s): %.2f грн", iban, ownerName, balance);
    }
}

class SavingsAccount extends BankAccount {
    private double interestRate;
    private double minBalance;

    public SavingsAccount(String iban, String ownerName, double initialBalance, double interestRate, double minBalance) {
        super(iban, ownerName, initialBalance);
        this.interestRate = interestRate;
        this.minBalance = minBalance;
    }

    @Override
    public boolean withdraw(double amount) {
        if (amount > 0 && balance - amount >= minBalance) {
            return super.withdraw(amount);
        }
        System.out.printf(Locale.US, "Відмова: не можна знизити баланс нижче %.2f грн%n", minBalance);
        return false;
    }

    public void applyInterest() {
        deposit(balance * (interestRate / 100.0));
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "Savings{%s, ставка=%.1f%%, мін.залишок=%.2f грн}",
                super.toString(), interestRate, minBalance);
    }
}

class CreditAccount extends BankAccount {
    private double creditLimit;
    private double feePercent;

    public CreditAccount(String iban, String ownerName, double initialBalance, double creditLimit, double feePercent) {
        super(iban, ownerName, initialBalance);
        this.creditLimit = creditLimit;
        this.feePercent = feePercent;
    }

    @Override
    public boolean withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Відмова: некоректна сума.");
            return false;
        }
        if (balance >= amount) {
            return super.withdraw(amount);
        }
        double borrowed = amount - Math.max(0.0, balance);
        double fee = borrowed * (feePercent / 100.0);
        if (balance - amount - fee < -creditLimit) {
            System.out.printf(Locale.US, "Відмова: перевищено кредитний ліміт %.2f грн%n", creditLimit);
            return false;
        }
        balance -= (amount + fee);
        return true;
    }

    public double getCurrentDebt() {
        return balance < 0 ? -balance : 0.0;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "Credit{%s, ліміт=%.2f грн, борг=%.2f грн}",
                super.toString(), creditLimit, getCurrentDebt());
    }
}

public class Task2BankingHierarchy {
    public static void main(String[] args) {
        SavingsAccount savings = new SavingsAccount("UA101", "Олена Коваль", 5000.0, 12.0, 1000.0);
        System.out.println("Ощадний рахунок: " + savings);
        savings.withdraw(4500.0);
        savings.applyInterest();
        System.out.println("Після нарахування 12%: " + savings);

        System.out.println();

        CreditAccount credit = new CreditAccount("UA202", "Максим Бондар", 2000.0, 10000.0, 2.0);
        System.out.println("Кредитний рахунок: " + credit);
        boolean ok = credit.withdraw(5000.0);
        System.out.println("Покупка на 5000 грн: " + (ok ? "успішно" : "відмова"));
        System.out.println("Стан рахунку: " + credit);
    }
}
