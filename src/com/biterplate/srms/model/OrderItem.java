package com.biterplate.srms.model;

/** One line in an order: a MenuItem and a quantity. */
public class OrderItem {
    private final MenuItem item;
    private int quantity;

    public OrderItem(MenuItem item, int quantity) {
        if (item == null)   throw new IllegalArgumentException("Item cannot be null.");
        if (quantity <= 0)  throw new IllegalArgumentException("Quantity must be positive.");
        this.item     = item;
        this.quantity = quantity;
    }

    public double getLineTotal() { return item.calculatePrice() * quantity; }

    public MenuItem getItem()    { return item; }
    public int getQuantity()     { return quantity; }

    @Override
    public String toString() {
        return String.format("  %-26s x%d  GBP%.2f", item.getName(), quantity, getLineTotal());
    }
}
