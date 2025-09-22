// App.java
package com.foodapp;
import com.foodapp.model.*;
import com.foodapp.service.*;
import com.foodapp.util.InMemoryData;
import java.util.*;
import java.util.concurrent.*;

public class App {
    public static void main(String[] args) throws Exception {
        seed();

        var notifier = new NotificationService();
        var tracker = new DeliveryTracker();
        var orders = new OrderService(notifier, tracker);
        var restSvc = new RestaurantService();

        Customer alice = new RegularCustomer(1, "Alice", "alice@example.com");
        Customer bob   = new PremiumCustomer(2, "Bob",   "bob@example.com");

        Restaurant r = restSvc.findByNameOrThrow("Dragon Dosa");
        MenuItem masala = r.findMenuItem(1001).orElseThrow();
        MenuItem filterCoffee = r.findMenuItem(1002).orElseThrow();

        Order o1 = new PickupOrder(UUID.randomUUID().toString(), alice, r, List.of(masala, filterCoffee));
        Order o2 = new DeliveryOrder(UUID.randomUUID().toString(), bob, r, List.of(masala, masala));

        // simulate concurrency
        List<Future<Order>> futures = List.of(orders.placeOrderAsync(o1), orders.placeOrderAsync(o2));
        for (Future<Order> f : futures) {
            Order o = f.get(); // wait each to finish processing (not delivery completion)
            System.out.println(o); // uses toString()
        }

        // peek top restaurants (TreeSet)
        System.out.println("Top restaurants: " + restSvc.topN(3));

        Thread.sleep(3500); // let delivery tracker mark completion
        notifier.close(); orders.close();
        System.out.println("Done.");
    }

    private static void seed() {
        Restaurant dosa = new Restaurant(10, "Dragon Dosa", 4.6);
        dosa.addMenuItem(new MenuItem(1001, "Masala Dosa", 4.50));
        dosa.addMenuItem(new MenuItem(1002, "Filter Coffee", 2.00));

        Restaurant pizza = new Restaurant(11, "Zeta Pizza", 4.8);
        pizza.addMenuItem(new MenuItem(1101, "Margherita", 6.99));

        InMemoryData.addRestaurant(dosa);
        InMemoryData.addRestaurant(pizza);
    }
}