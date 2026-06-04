package com.biterplate.srms.kitchen;

import com.biterplate.srms.model.Order;

/** Concrete Command — wraps the "prepare" action. */
public class PrepareOrderCommand implements Command {
    private final Chef chef;
    private final Order order;

    public PrepareOrderCommand(Chef chef, Order order) {
        this.chef  = chef;
        this.order = order;
    }

    @Override public void execute() { chef.prepare(order); }
    @Override public void undo()    { chef.cancel(order); }
    @Override public String description() {
        return "Prepare Order #" + order.getId();
    }
}
