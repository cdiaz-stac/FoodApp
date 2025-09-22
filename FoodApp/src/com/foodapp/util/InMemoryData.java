// com/foodapp/util/InMemoryData.java
package com.foodapp.util;

import com.foodapp.model.*;
import java.util.*;

public class InMemoryData {
    // Fast lookups
    public static final Map<Long, Restaurant> restaurantsById = new HashMap<>();
    public static final Map<String, Long> restaurantNameToId = new HashMap<>();
    // Sorted set of top-rated restaurants
    public static final TreeSet<Restaurant> topRated = new TreeSet<>();

    public static Restaurant addRestaurant(Restaurant r) {
        restaurantsById.put(r.getId(), r);
        restaurantNameToId.put(r.getName().toLowerCase(), r.getId());
        topRated.add(r);
        return r;
    }

    public static Optional<Restaurant> findByName(String name) {
        Long id = restaurantNameToId.get(name.toLowerCase());
        return (id == null) ? Optional.empty() : Optional.of(restaurantsById.get(id));
    }
}