// com/foodapp/model/Customer.java
package com.foodapp.model;

public abstract class Customer {
    private final long id;
    private String name;
    private String email;

    protected Customer(long id, String name, String email) {
        this.id = id; this.name = name; this.email = email;
    }
    public long getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public void setName(String name) { this.name = name; }
    public void setEmail(String email) { this.email = email; }

    /** discount in [0,1), applied to subtotal before taxes/fees */
    public abstract double discountRate();

    @Override public String toString() {
        return "Customer{id=%d, name='%s', email='%s', type=%s}"
               .formatted(id, name, email, getClass().getSimpleName());
    }
}