package com.biterplate.srms.kitchen;

import com.biterplate.srms.model.Order;

/** COMMAND receiver — knows how to prepare and cancel an order. */
public class Chef {
    private final String name;

    public Chef(String name) { this.name = name; }

    public void prepare(Order o) {
        o.setStatus(com.biterplate.srms.model.OrderStatus.IN_PREPARATION);
        System.out.printf("  [Chef %s] Preparing order #%d (Table %d)%n",
                name, o.getId(), o.getTableNumber());
    }

    public void cancel(Order o) {
        o.setStatus(com.biterplate.srms.model.OrderStatus.CANCELLED);
        System.out.printf("  [Chef %s] CANCELLED order #%d (Table %d)%n",
                name, o.getId(), o.getTableNumber());
    }

    public void markReady(Order o) {
        o.setStatus(com.biterplate.srms.model.OrderStatus.READY);
        System.out.printf("  [Chef %s] Order #%d is READY%n", name, o.getId());
    }

    public String getName() { return name; }
}
