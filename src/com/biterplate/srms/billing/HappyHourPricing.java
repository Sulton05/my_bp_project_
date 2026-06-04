package com.biterplate.srms.billing;

import com.biterplate.srms.model.Order;

/** Strategy 2 — 20% discount during happy hour. */
public class HappyHourPricing implements PricingStrategy {
    private static final double DISCOUNT = 0.20;

    @Override
    public double calculateTotal(Order order) {
        double sub = order.calculateSubtotal();
        return sub - (sub * DISCOUNT);
    }

    @Override public String getDescription() { return "Happy Hour Pricing (20% off)"; }
}
