/**
 * @author Prahlad Yadav
 * @version 1.0
 * @since 2026-02-14
 */
package SOLIDPrinciples.OCP;

/*
 * Topic: Open/Closed Principle.
 * Problem: Classes should be open for extension but closed for modification, so new behavior should come from new implementations.
 * Core Entities: DiscountStrategy interface, concrete strategies, and BillingService context.
 * Important 1: Avoid long if-else chains that must be edited every time a new business rule arrives.
 * Important 2: OCP works best when behavior changes through abstractions and composition.
 * Interview Focus: This principle is often explained using strategy or payment/discount examples.
 */
public class OCPDemo {
    public static void main(String[] args) {
        BillingService billingService = new BillingService(new FestivalDiscount());
        System.out.println("Festival final amount: " + billingService.finalAmount(1000));

        billingService = new BillingService(new PremiumCustomerDiscount());
        System.out.println("Premium final amount: " + billingService.finalAmount(1000));
    }
}

interface DiscountStrategy {
    double apply(double price);
}

class FestivalDiscount implements DiscountStrategy {
    @Override
    public double apply(double price) {
        return price * 0.9;
    }
}

class PremiumCustomerDiscount implements DiscountStrategy {
    @Override
    public double apply(double price) {
        return price * 0.8;
    }
}

class BillingService {
    private final DiscountStrategy discountStrategy;

    BillingService(DiscountStrategy discountStrategy) {
        this.discountStrategy = discountStrategy;
    }

    public double finalAmount(double originalPrice) {
        return discountStrategy.apply(originalPrice);
    }
}
