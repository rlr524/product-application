package com.emiyaconsulting.productapplication;

public class Product {
    private String name;
    private String description;
    private double price;
    protected static int count;

    public Product() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return super.toString();
    }

    public static int getCount() {
        return count;
    }
}
