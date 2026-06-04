package com.biterplate.srms.billing;

import com.biterplate.srms.model.Order;

/**
 * FACADE — exposes a simple interface over tax, tip, and strategy logic.
 * STRATEGY — swaps pricing algorithm at runtime without changing this class.
 */
public class Bill {
    private static final double VAT_RATE = 0.20;

    private PricingStrategy strategy;

    public Bill() {
        this.strategy = new StandardPricing();   // sensible default
    }

    /** Swap pricing strategy at runtime — Strategy Pattern. */
    public void setStrategy(PricingStrategy strategy) {
        if (strategy == null) throw new IllegalArgumentException("Strategy cannot be null.");
        this.strategy = strategy;
    }

    public double generate(Order order) {
        if (order == null) throw new IllegalArgumentException("Order cannot be null.");
        return strategy.calculateTotal(order);
    }

    public double generateWithVat(Order order) {
        double net = generate(order);
        return net * (1 + VAT_RATE);
    }

    public void printBill(Order order) {
        double net  = generate(order);
        double vat  = net * VAT_RATE;
        double total = net + vat;

        System.out.println("=".repeat(50));
        System.out.println("         BITEPLATE RESTAURANT");
        System.out.println("=".repeat(50));
        System.out.printf("  Order #%d  |  Table %d  |  %s%n",
                order.getId(), order.getTableNumber(), order.getTimestampStr());
        System.out.println("-".repeat(50));
        order.getItems().forEach(System.out::println);
        System.out.println("-".repeat(50));
        System.out.printf("  Pricing:    %s%n", strategy.getDescription());
        System.out.printf("  Net total:  GBP%.2f%n", net);
        System.out.printf("  VAT (20%%):  GBP%.2f%n", vat);
        System.out.printf("  TOTAL DUE:  GBP%.2f%n", total);
        System.out.println("=".repeat(50));
    }

    public PricingStrategy getStrategy() { return strategy; }
}
