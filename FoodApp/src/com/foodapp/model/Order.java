// com/foodapp/model/Order.java
package com.foodapp.model;

import java.time.Instant;
import java.util.*;

public abstract class Order {
    public enum Status { CREATED, PAID, PROCESSING, READY, OUT_FOR_DELIVERY, COMPLETED, FAILED }
    private final String orderId;
    private final Customer customer;
    private final Restaurant restaurant;
    private final List<MenuItem> items = new ArrayList<>();
    private Status status = Status.CREATED;
    private final Instant createdAt = Instant.now();

    protected Order(String orderId, Customer customer, Restaurant restaurant, List<MenuItem> items) {
        this.orderId = orderId; this.customer = customer; this.restaurant = restaurant;
        this.items.addAll(items);
    }

    public String getOrderId() { return orderId; }
    public Customer getCustomer() { return customer; }
    public Restaurant getRestaurant() { return restaurant; }
    public List<MenuItem> getItems() { return Collections.unmodifiableList(items); }
    public Status getStatus() { return status; }
    public void setStatus(Status s) { this.status = s; }
    public Instant getCreatedAt() { return createdAt; }

    public double subtotal() { return items.stream().mapToDouble(MenuItem::getPrice).sum(); }
    public double discount() { return subtotal() * customer.discountRate(); }
    public double taxes() { return (subtotal() - discount()) * 0.10; } // example 10%
    public double fees() { return platformFee(); }

    /** Hook for polymorphic fees */
    protected abstract double platformFee();

    public double totalAmount() { return subtotal() - discount() + taxes() + fees(); }

    /** Polymorphic processing flow */
    public abstract void process();

    @Override public String toString() {
        return "Order{%s, customer=%s, restaurant=%s, items=%d, total=%.2f, status=%s}"
               .formatted(orderId, customer.getName(), restaurant.getName(), items.size(), totalAmount(), status);
    }
}