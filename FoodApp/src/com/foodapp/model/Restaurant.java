
// com/foodapp/model/Restaurant.java
package com.foodapp.model;

import java.util.*;

public class Restaurant implements Comparable<Restaurant> {
    private final long id;
    private String name;
    private double rating; // 0..5
    private final Map<Long, MenuItem> menu = new HashMap<>();

    public Restaurant(long id, String name, double rating) {
        this.id = id; this.name = name; this.rating = rating;
    }
    public long getId() { return id; }
    public String getName() { return name; }
    public double getRating() { return rating; }
    public void setName(String name) { this.name = name; }
    public void setRating(double rating) { this.rating = rating; }
    public Collection<MenuItem> getMenuItems() { return menu.values(); }
    public void addMenuItem(MenuItem item) { menu.put(item.getId(), item); }
    public Optional<MenuItem> findMenuItem(long itemId) { return Optional.ofNullable(menu.get(itemId)); }

    @Override public int compareTo(Restaurant o) {
        int cmp = Double.compare(o.rating, this.rating); // desc by rating
        return (cmp != 0) ? cmp : Long.compare(this.id, o.id);
    }

    @Override public String toString() {
        return "Restaurant{id=%d, name='%s', rating=%.1f, menu=%d items}"
                .formatted(id, name, rating, menu.size());
    }
}