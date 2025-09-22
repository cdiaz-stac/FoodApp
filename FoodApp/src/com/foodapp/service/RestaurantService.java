// com/foodapp/service/RestaurantService.java
package com.foodapp.service;

import com.foodapp.exception.RestaurantNotFoundException;
import com.foodapp.model.Restaurant;
import com.foodapp.util.InMemoryData;
import java.util.*;

public class RestaurantService {
    public Restaurant findByNameOrThrow(String name) {
        return InMemoryData.findByName(name)
                .orElseThrow(() -> new RestaurantNotFoundException("No restaurant: " + name));
    }
    public List<Restaurant> topN(int n) {
        return InMemoryData.topRated.stream().limit(n).toList();
    }
}