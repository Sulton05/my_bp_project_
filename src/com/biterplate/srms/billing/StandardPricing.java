package com.biterplate.srms.billing;

import com.biterplate.srms.model.Order;

/** Strategy 1 — no discount. */
public class StandardPricing implements PricingStrategy {
    @Override
    public double calculateTotal(Order order) {
        return order.calculateSubtotal();
    }

    @Override public String getDescription() { return "Standard Pricing (0% off)"; }
}
