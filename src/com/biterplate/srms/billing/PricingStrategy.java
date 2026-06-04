package com.biterplate.srms.billing;

import com.biterplate.srms.model.Order;

/**
 * STRATEGY PATTERN — interface.
 * Defines the contract all pricing algorithms must satisfy.
 */
public interface PricingStrategy {
    double calculateTotal(Order order);
    String getDescription();
}
