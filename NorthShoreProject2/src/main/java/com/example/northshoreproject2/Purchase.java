package com.example.northshoreproject2;

public abstract class Purchase {
    private String name;
    private double price;

    public Purchase(String n, double p) {
        name = n;
        price = p;
    }

    public double getPrice() {
        return price;
    }
}
