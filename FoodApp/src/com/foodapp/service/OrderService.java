// com/foodapp/service/OrderService.java
package com.foodapp.service;

import com.foodapp.exception.PaymentFailedException;
import com.foodapp.model.*;
import java.util.*;
import java.util.concurrent.*;

public class OrderService implements AutoCloseable {
    private final ExecutorService orderPool = Executors.newFixedThreadPool(8);
    private final NotificationService notifier;
    private final DeliveryTracker deliveryTracker;
    private final List<Order> allOrders = new CopyOnWriteArrayList<>();

    public OrderService(NotificationService notifier, DeliveryTracker tracker) {
        this.notifier = notifier; this.deliveryTracker = tracker;
    }

    public Future<Order> placeOrderAsync(Order order) {
        allOrders.add(order);
        return orderPool.submit(() -> {
            try {
                charge(order); // may throw PaymentFailedException
                order.setStatus(Order.Status.PAID);
                order.process();
                notifier.notifyCustomer(order.getCustomer(), "Order " + order.getOrderId() + " is " + order.getStatus());
                if (order instanceof DeliveryOrder) deliveryTracker.track((DeliveryOrder) order);
                return order;
            } catch (PaymentFailedException e) {
                order.setStatus(Order.Status.FAILED);
                notifier.notifyCustomer(order.getCustomer(), "Payment failed: " + e.getMessage());
                return order;
            } catch (Exception e) {
                order.setStatus(Order.Status.FAILED);
                notifier.notifyCustomer(order.getCustomer(), "Order failed");
                return order;
            }
        });
    }

    private void charge(Order order) throws PaymentFailedException {
        // Dummy gateway logic; randomly fail 5%:
        if (Math.random() < 0.05) throw new PaymentFailedException("Gateway timeout");
        // else success
    }

    public List<Order> getAllOrders() { return Collections.unmodifiableList(allOrders); }

    @Override public void close() { orderPool.shutdownNow(); }
}