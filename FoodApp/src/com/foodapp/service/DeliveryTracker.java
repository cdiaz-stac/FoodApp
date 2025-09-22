// com/foodapp/service/DeliveryTracker.java
package com.foodapp.service;

import com.foodapp.model.DeliveryOrder;
import com.foodapp.model.Order;
import java.util.concurrent.*;

public class DeliveryTracker {
    private final ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);

    public void track(DeliveryOrder order) {
        scheduler.schedule(() -> {
            order.setStatus(Order.Status.COMPLETED);
            System.out.println("[TRACK] Order " + order.getOrderId() + " delivered.");
        }, 3, TimeUnit.SECONDS);
    }}