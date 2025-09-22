
// com/foodapp/service/NotificationService.java
package com.foodapp.service;

import com.foodapp.model.Customer;
import java.util.concurrent.*;

public class NotificationService implements AutoCloseable {
    private final ExecutorService notifPool = Executors.newSingleThreadExecutor();

    public void notifyCustomer(Customer c, String msg) {
        notifPool.submit(() -> System.out.println("[NOTIFY] to %s: %s".formatted(c.getEmail(), msg)));
    }

    @Override public void close() { notifPool.shutdownNow(); }
}