package com.biterplate.srms.billing;

import com.biterplate.srms.model.Order;

/** Strategy 3 — 10% discount + free soft drink (GBP2.50 credit). */
public class LoyaltyCardPricing implements PricingStrategy {
    private static final double DISCOUNT      = 0.10;
    private static final double FREE_DRINK    = 2.50;

    @Override
    public double calculateTotal(Order order) {
        double sub = order.calculateSubtotal();
        double afterDiscount = sub - (sub * DISCOUNT);
        return Math.max(0, afterDiscount - FREE_DRINK);
    }

    @Override public String getDescription() { return "Loyalty Card Pricing (10% off + free soft drink)"; }
}
