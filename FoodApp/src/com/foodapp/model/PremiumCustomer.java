// com/foodapp/model/PremiumCustomer.java
package com.foodapp.model;
public class PremiumCustomer extends Customer {
    public PremiumCustomer(long id, String name, String email) {
        super(id, name, email);
    }
    @Override public double discountRate() { return 0.10; } // 10%
}
