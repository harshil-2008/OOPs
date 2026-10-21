import java.util.Scanner;

@FunctionalInterface
interface DiscountRule {
    double apply(double price);
}

public class DiscountEngine {
    public static void main(String[] args) {
        double[] prices = { 100.0, 500.0, 1200.0, 2500.0 };

        DiscountRule festive10 = p -> p * 0.90;
        DiscountRule flatFifty = p -> Math.max(0, p - 50.0);
        DiscountRule vipTwenty = p -> p * 0.80;

        System.out.println("===== Discount Engine =====");
        System.out.println("Original Prices: 100, 500, 1200, 2500");

        DiscountRule chosenRule = festive10;
        System.out.println("\nApplying 10% Festive Discount:");
        for (double p : prices) {
            System.out.printf("Rs. %7.2f -> Rs. %7.2f%n", p, chosenRule.apply(p));
        }

        chosenRule = flatFifty;
        System.out.println("\nApplying Flat Rs. 50 Off:");
        for (double p : prices) {
            System.out.printf("Rs. %7.2f -> Rs. %7.2f%n", p, chosenRule.apply(p));
        }
    }
}
