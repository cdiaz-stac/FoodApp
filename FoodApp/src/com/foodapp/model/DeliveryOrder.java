// com/foodapp/model/DeliveryOrder.java
package com.foodapp.model;

public class DeliveryOrder extends Order {
    public DeliveryOrder(String id, Customer c, Restaurant r, java.util.List<MenuItem> items) {
        super(id, c, r, items);
    }
    @Override protected double platformFee() { return 3.00 + 2.50; } // delivery surcharge
    @Override public void process() {
        setStatus(Status.PROCESSING);
        // simulate making + handoff to courier...
        setStatus(Status.OUT_FOR_DELIVERY);
    }
}