package semester1.practice10.homework;

import java.util.Locale;

interface CashbackCapable {
    double MAX_CASHBACK_UAH = 500.0;
    double getCashbackRate();

    default double calculateCashback(double baseAmount) {
        return Math.min(MAX_CASHBACK_UAH, baseAmount * getCashbackRate());
    }
}

interface Refundable {
    boolean requestRefund();
}

interface BlockchainVerifiable {
    String getTxHash();
    int getConfirmations();

    default boolean isFinalized() {
        return getConfirmations() >= 12;
    }
}

abstract class Payment {
    private final String txId;
    private final double baseAmountUah;
    private boolean processed;

    public Payment(String txId, double baseAmountUah) {
        this.txId = txId;
        this.baseAmountUah = baseAmountUah;
    }

    public abstract double calculateFee();
    public abstract String getPaymentChannel();

    public final boolean process() {
        if (baseAmountUah <= 0 || processed) {
            return false;
        }
        processed = true;
        return true;
    }

    public final double getTotalCharged() {
        return baseAmountUah + calculateFee();
    }

    public String getTxId() { return txId; }
    public double getBaseAmount() { return baseAmountUah; }
    public boolean isProcessed() { return processed; }
}

class PremiumCardPayment extends Payment implements CashbackCapable, Refundable {
    private final double cashbackRate;
    private boolean refunded;

    public PremiumCardPayment(String txId, double amount, double cashbackRate) {
        super(txId, amount);
        this.cashbackRate = cashbackRate;
    }

    @Override
    public double calculateFee() { return getBaseAmount() * 0.01; }

    @Override
    public String getPaymentChannel() { return "Visa Infinite"; }

    @Override
    public double getCashbackRate() { return cashbackRate; }

    @Override
    public boolean requestRefund() {
        if (isProcessed() && !refunded) {
            refunded = true;
            return true;
        }
        return false;
    }
}

class CryptoUsdtPayment extends Payment implements CashbackCapable, BlockchainVerifiable {
    private final String txHash;
    private final int confirmations;

    public CryptoUsdtPayment(String txId, double amount, String txHash, int confirmations) {
        super(txId, amount);
        this.txHash = txHash;
        this.confirmations = confirmations;
    }

    @Override
    public double calculateFee() { return 40.0; }

    @Override
    public String getPaymentChannel() { return "USDT TRC-20"; }

    @Override
    public double getCashbackRate() { return 0.01; }

    @Override
    public String getTxHash() { return txHash; }

    @Override
    public int getConfirmations() { return confirmations; }
}

final class TaxTreasuryPayment extends Payment implements Refundable {
    private boolean refunded;

    public TaxTreasuryPayment(String txId, double amount) {
        super(txId, amount);
    }

    @Override
    public double calculateFee() { return 0.0; }

    @Override
    public String getPaymentChannel() { return "ДержКазначейство"; }

    @Override
    public boolean requestRefund() {
        if (isProcessed() && !refunded) {
            refunded = true;
            return true;
        }
        return false;
    }
}

public class Task2SmartPaymentAndAuditGateway {
    public static void auditLedger(Payment[] ledger) {
        double totalAmount = 0.0;
        double totalFees = 0.0;
        double totalCashback = 0.0;
        boolean refundDone = false;

        System.out.println("Проведення транзакцій:");
        for (Payment tx : ledger) {
            boolean ok = tx.process();
            totalAmount += tx.getBaseAmount();
            totalFees += tx.calculateFee();
            System.out.printf("  %s | %s (%s): %.2f грн, комісія %.2f грн, разом %.2f грн%n",
                    ok ? "OK" : "ERR", tx.getTxId(), tx.getPaymentChannel(),
                    tx.getBaseAmount(), tx.calculateFee(), tx.getTotalCharged());

            if (tx instanceof CashbackCapable cash) {
                double paid = cash.calculateCashback(tx.getBaseAmount());
                totalCashback += paid;
                System.out.printf("    Кешбек (%.0f%%): %.2f грн%n", cash.getCashbackRate() * 100, paid);
            }
            if (tx instanceof BlockchainVerifiable chain) {
                System.out.printf("    Блокчейн: hash=%s, підтверджень=%d (finalized=%b)%n",
                        chain.getTxHash(), chain.getConfirmations(), chain.isFinalized());
            }
            if (!refundDone && tx instanceof Refundable ref) {
                refundDone = true;
                System.out.println("    Повернення " + tx.getTxId() + ": " + (ref.requestRefund() ? "успішно" : "відмова"));
            }
        }

        System.out.println("\nПідсумок:");
        System.out.printf("  Оборот: %.2f грн%n", totalAmount);
        System.out.printf("  Комісії: %.2f грн%n", totalFees);
        System.out.printf("  Кешбек: %.2f грн%n", totalCashback);
    }

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);

        Payment[] ledger = {
            new PremiumCardPayment("TX-101", 20000.0, 0.03),
            new CryptoUsdtPayment("TX-102", 8500.0, "0x9f8a...c4", 18),
            new TaxTreasuryPayment("TX-103", 5000.0)
        };

        auditLedger(ledger);
    }
}
