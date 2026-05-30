package repository;

import lombok.Getter;
import models.Order;
import models.Restaurant;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

public class RestaurantRepository {
    private final ConcurrentHashMap<String, Restaurant> restaurants = new ConcurrentHashMap<>();
    @Getter
    private static final RestaurantRepository instance = new RestaurantRepository();

    private RestaurantRepository() { }

    public void save(Restaurant restaurant) {
        restaurants.put(restaurant.getRestaurantId(), restaurant);
    }

    public Restaurant findById(String orderId) {
        return restaurants.get(orderId);
    }

    public void deleteById(String orderId) {
        restaurants.remove(orderId);
    }

    public List<Restaurant> getAll() {
        return new ArrayList<>(restaurants.values());
    }
}
