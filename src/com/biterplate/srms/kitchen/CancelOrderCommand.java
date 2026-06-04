package com.biterplate.srms.kitchen;

import com.biterplate.srms.model.Order;

/** Concrete Command — wraps the "cancel" action. */
public class CancelOrderCommand implements Command {
    private final Chef chef;
    private final Order order;

    public CancelOrderCommand(Chef chef, Order order) {
        this.chef  = chef;
        this.order = order;
    }

    @Override public void execute() { chef.cancel(order); }
    @Override public void undo()    { chef.prepare(order); }
    @Override public String description() {
        return "Cancel Order #" + order.getId();
    }
}
