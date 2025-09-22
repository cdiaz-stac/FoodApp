// com/foodapp/model/RegularCustomer.java
package com.foodapp.model;
public class RegularCustomer extends Customer {
    public RegularCustomer(long id, String name, String email) {
        super(id, name, email);
    }
    @Override public double discountRate() { return 0.0; }
}