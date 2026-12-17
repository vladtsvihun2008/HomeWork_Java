package semester1.practice14.homework;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

record Order(String orderId, String category, double amount) {}

record Payment(String orderId, double paidAmount) {}

record ReconciliationResult(
        int matchedCount,
        int unpaidCount,
        int mismatchCount,
        long operationsCount,
        double elapsedMs,
        Map<String, Double> revenueByCategory
) {}

public class Task4OrderAnalyticsOptimizer {
    private static final int TOTAL_ORDERS = 10_000;

    private static void classifyOrder(Order order, Payment found, int[] counts, Map<String, Double> revenue) {
        if (found == null) {
            counts[1]++;
        } else if (Double.compare(found.paidAmount(), order.amount()) == 0) {
            counts[0]++;
            revenue.merge(order.category(), order.amount(), Double::sum);
        } else {
            counts[2]++;
        }
    }

    public static ReconciliationResult reconcileNaiveO2(List<Order> orders, List<Payment> payments) {
        long startNs = System.nanoTime();
        int[] counts = new int[3];
        long operations = 0;
        Map<String, Double> revenue = new HashMap<>();

        for (Order order : orders) {
            Payment found = null;
            for (Payment payment : payments) {
                operations++;
                if (payment.orderId().equals(order.orderId())) {
                    found = payment;
                    break;
                }
            }
            classifyOrder(order, found, counts, revenue);
        }

        double elapsedMs = (System.nanoTime() - startNs) / 1_000_000.0;
        return new ReconciliationResult(counts[0], counts[1], counts[2], operations, elapsedMs, revenue);
    }

    public static ReconciliationResult reconcileFastON(List<Order> orders, List<Payment> payments) {
        long startNs = System.nanoTime();
        int[] counts = new int[3];
        long operations = 0;
        Map<String, Double> revenue = new HashMap<>();

        Map<String, Payment> paymentIndex = new HashMap<>(payments.size() * 2);
        for (Payment payment : payments) {
            paymentIndex.put(payment.orderId(), payment);
            operations++;
        }

        for (Order order : orders) {
            Payment found = paymentIndex.get(order.orderId());
            operations++;
            classifyOrder(order, found, counts, revenue);
        }

        double elapsedMs = (System.nanoTime() - startNs) / 1_000_000.0;
        return new ReconciliationResult(counts[0], counts[1], counts[2], operations, elapsedMs, revenue);
    }

    public static void main(String[] args) {
        List<Order> orders = new ArrayList<>(TOTAL_ORDERS);
        List<Payment> payments = new ArrayList<>(TOTAL_ORDERS);

        String[] categories = {"Books", "Electronics", "Gaming", "Home"};
        double[] prices = {100.0, 150.0, 200.0, 250.0};

        for (int i = 1; i <= TOTAL_ORDERS; i++) {
            String orderId = String.format("ORD-%05d", i);
            int idx = i % 4;
            double amount = prices[idx];
            orders.add(new Order(orderId, categories[idx], amount));

            if (i % 100 == 0) continue;
            double paid = (i % 200 == 55) ? amount - 10.0 : amount;
            payments.add(new Payment(orderId, paid));
        }
        Collections.reverse(payments);

        System.out.println("Замовлень: " + orders.size() + ", оплат: " + payments.size());

        ReconciliationResult naive = reconcileNaiveO2(orders, payments);
        ReconciliationResult fast = reconcileFastON(orders, payments);

        System.out.printf(Locale.US, "O(n^2): matched=%d, unpaid=%d, mismatch=%d, ops=%d, час=%.2f мс%n",
                naive.matchedCount(), naive.unpaidCount(), naive.mismatchCount(),
                naive.operationsCount(), naive.elapsedMs());
        System.out.printf(Locale.US, "O(n):   matched=%d, unpaid=%d, mismatch=%d, ops=%d, час=%.2f мс%n",
                fast.matchedCount(), fast.unpaidCount(), fast.mismatchCount(),
                fast.operationsCount(), fast.elapsedMs());

        boolean resultsMatch = naive.matchedCount() == fast.matchedCount()
                && naive.unpaidCount() == fast.unpaidCount()
                && naive.mismatchCount() == fast.mismatchCount()
                && naive.revenueByCategory().equals(fast.revenueByCategory());
        double opsRatio = (double) naive.operationsCount() / fast.operationsCount();
        System.out.println("Результати збігаються: " + resultsMatch);
        System.out.printf(Locale.US, "Операцій менше у %.2f раза%n", opsRatio);

        double totalRevenue = 0.0;
        System.out.println("\nВиручка за категоріями:");
        for (Map.Entry<String, Double> entry : fast.revenueByCategory().entrySet()) {
            System.out.printf(Locale.US, "  %-12s : %.2f грн%n", entry.getKey(), entry.getValue());
            totalRevenue += entry.getValue();
        }
        System.out.printf(Locale.US, "Разом: %.2f грн%n", totalRevenue);

        assert resultsMatch;
        assert fast.matchedCount() == 9850 && fast.unpaidCount() == 100 && fast.mismatchCount() == 50;
        assert naive.operationsCount() == 49_999_950L && fast.operationsCount() == 19_900L;
        assert Math.abs(fast.revenueByCategory().get("Books") - 240_000.0) < 0.001;
        assert Math.abs(fast.revenueByCategory().get("Electronics") - 375_000.0) < 0.001;
        assert Math.abs(fast.revenueByCategory().get("Gaming") - 500_000.0) < 0.001;
        assert Math.abs(fast.revenueByCategory().get("Home") - 612_500.0) < 0.001;
        assert Math.abs(totalRevenue - 1_727_500.0) < 0.001;
    }
}
