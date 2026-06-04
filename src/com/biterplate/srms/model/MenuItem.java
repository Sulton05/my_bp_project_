package com.biterplate.srms.model;

/**
 * Abstract base class for all menu items.
 * Demonstrates ABSTRACTION and ENCAPSULATION.
 */
public abstract class MenuItem {
    private final String name;
    private final double basePrice;
    private final String allergens;

    public MenuItem(String name, double basePrice, String allergens) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Item name cannot be empty.");
        if (basePrice < 0)                  throw new IllegalArgumentException("Price cannot be negative.");
        this.name      = name;
        this.basePrice = basePrice;
        this.allergens = (allergens == null || allergens.isBlank()) ? "None" : allergens;
    }

    /** POLYMORPHISM — each subclass applies its own pricing logic. */
    public abstract double calculatePrice();
    public abstract String getCategory();

    public String describe() {
        return String.format("[%s] %-24s GBP%.2f  (Allergens: %s)",
                getCategory(), name, calculatePrice(), allergens);
    }

    public String getName()      { return name; }
    public double getBasePrice() { return basePrice; }
    public String getAllergens() { return allergens; }
}
