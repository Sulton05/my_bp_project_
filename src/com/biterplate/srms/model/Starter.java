package com.biterplate.srms.model;

/** INHERITANCE — specialises MenuItem for starters. */
public class Starter extends MenuItem {
    public Starter(String name, double price, String allergens) {
        super(name, price, allergens);
    }
    @Override public double calculatePrice() { return getBasePrice(); }
    @Override public String getCategory()    { return "Starter"; }
}
