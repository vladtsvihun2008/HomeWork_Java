package semester1.practice01.homework;

public class Task2ThreeDigitNumber {
    public static void main(String[] args) {
        int num = 742;

        int hundreds = num / 100;
        int tens = (num / 10) % 10;
        int ones = num % 10;

        int sum = hundreds + tens + ones;
        int product = hundreds * tens * ones;
        int reversed = ones * 100 + tens * 10 + hundreds;
        boolean isEven = sum % 2 == 0;

        System.out.println("Число: " + num);
        System.out.println("Сотні: " + hundreds + ", Десятки: " + tens + ", Одиниці: " + ones);
        System.out.println("Сума цифр: " + sum);
        System.out.println("Добуток цифр: " + product);
        System.out.println("Перевернуте число: " + reversed);
        System.out.println("Сума парна: " + isEven);
    }
}
