package search.service;

import models.Restaurant;
import repository.RestaurantRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class SearchService {
    private final RestaurantRepository restaurantRepository = RestaurantRepository.getInstance();

    public List<Restaurant> findByLoc(String location) {
        return restaurantRepository.getAll().stream().filter(restaurant -> {
            return Objects.equals(restaurant.getLocation(), location);
        }).toList();
    }
}
