package com.biterplate.srms.observer;

import com.biterplate.srms.model.Order;

/**
 * OBSERVER PATTERN — observer interface.
 * Implement this to receive notifications when an order status changes.
 */
public interface OrderObserver {
    void onOrderUpdated(Order order);
}
