import models.Restaurant;
import repository.RestaurantRepository;

import java.util.UUID;

public class RestaurantService {
    private final RestaurantRepository restaurantRepository = RestaurantRepository.getInstance();

    public Restaurant createRestaurant(String restaurantName, String restaurantAddress){
        Restaurant restaurant = new Restaurant(UUID.randomUUID().toString(),restaurantName,restaurantAddress);
        restaurantRepository.save(restaurant);
        return restaurant;
    }


}
