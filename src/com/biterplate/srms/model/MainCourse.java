package com.biterplate.srms.model;

public class MainCourse extends MenuItem {
    public MainCourse(String name, double price, String allergens) {
        super(name, price, allergens);
    }
    @Override public double calculatePrice() { return getBasePrice(); }
    @Override public String getCategory()    { return "Main"; }
}
