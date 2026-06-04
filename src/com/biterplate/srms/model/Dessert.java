package com.biterplate.srms.model;

public class Dessert extends MenuItem {
    public Dessert(String name, double price, String allergens) {
        super(name, price, allergens);
    }
    @Override public double calculatePrice() { return getBasePrice(); }
    @Override public String getCategory()    { return "Dessert"; }
}
