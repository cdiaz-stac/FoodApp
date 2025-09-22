// com/foodapp/model/MenuItem.java
package com.foodapp.model;

public class MenuItem {
    private final long id;
    private final String name;
    private final double price;

    public MenuItem(long id, String name, double price) {
        if (price < 0) throw new IllegalArgumentException("price < 0");
        this.id = id; this.name = name; this.price = price;
    }
    public long getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }

    @Override public String toString() {
        return "MenuItem{id=%d, name='%s', price=%.2f}".formatted(id, name, price);
    }
}