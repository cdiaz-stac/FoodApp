
// com/foodapp/model/PickupOrder.java
package com.foodapp.model;

public class PickupOrder extends Order {
    public PickupOrder(String id, Customer c, Restaurant r, java.util.List<MenuItem> items) {
        super(id, c, r, items);
    }
    @Override protected double platformFee() { return 3.00; }
    @Override public void process() {
        setStatus(Status.PROCESSING);
        // simulate making food...
        setStatus(Status.READY);
    }
}