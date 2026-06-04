package com.biterplate.srms.model;

public class Beverage extends MenuItem {
    private final boolean alcoholic;

    public Beverage(String name, double price, boolean alcoholic) {
        super(name, price, "None");
        this.alcoholic = alcoholic;
    }
    @Override public double calculatePrice() { return getBasePrice(); }
    @Override public String getCategory()    { return alcoholic ? "Beverage(A)" : "Beverage"; }
}
