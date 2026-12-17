package semester1.practice01.homework;

public class Task1CurrencyExchange {
    public static void main(String[] args) {
        double usd = 200.0;
        final double rate = 44.88;
        final double commissionPercent = 1.5;

        double total = usd * rate;
        double commission = total * (commissionPercent / 100.0);
        double netSum = total - commission;
        long cash = Math.round(netSum);

        System.out.println("Сума в USD: " + usd);
        System.out.println("Курс: " + rate);
        System.out.println("Сума в UAH до комісії: " + total);
        System.out.println("Комісія: " + commission);
        System.out.println("Чиста сума: " + netSum);
        System.out.println("До видачі готівкою: " + cash);
    }
}
