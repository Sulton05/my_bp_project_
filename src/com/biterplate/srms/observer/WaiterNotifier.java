package com.biterplate.srms.observer;

import com.biterplate.srms.model.Order;

public class WaiterNotifier implements OrderObserver {
    private final String waiterName;

    public WaiterNotifier(String waiterName) { this.waiterName = waiterName; }

    @Override
    public void onOrderUpdated(Order order) {
        System.out.printf("  [Waiter %s] Order #%d (Table %d) is now: %s%n",
                waiterName, order.getId(), order.getTableNumber(), order.getStatus());
    }
}
