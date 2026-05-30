import cart.service.CartService;
import checkout.service.CheckoutService;
import enums.PaymentMode;
import models.MenuItem;
import models.Restaurant;
import models.User;
import search.service.SearchService;

import java.util.List;

public class Simulation {
    public static void main(String[] args) {
        SearchService searchService = new SearchService();
        CartService cartService = new CartService();
        CheckoutService checkoutService = new CheckoutService();
        RestaurantService restaurantService = new RestaurantService();

        User deku = new User("deku","Midoriya");

        Restaurant restaurant = restaurantService.createRestaurant("OneForAll","hero~academy");
        MenuItem biryani = new MenuItem("i1","biryani",100.0);
        MenuItem raita = new MenuItem("i2","raita",30.0);
        MenuItem coke = new MenuItem("i3","coke",45.0);

        restaurant.addMenuItem(biryani);
        restaurant.addMenuItem(raita);
        restaurant.addMenuItem(coke);

        System.out.println(">>>>>User searches for restaurant near hero~academy");

        List<Restaurant> restaurantList = searchService.findByLoc("hero~academy");

        System.out.println("\nRestaurants near you:");
        for(Restaurant restaurant1 : restaurantList){
            System.out.println(restaurant1.getRestaurantName());
        }
        System.out.println("\n>>>>User picks OneForAll");

        Restaurant pickedRestaurant = restaurantList.get(0);
        for(MenuItem item : pickedRestaurant.getMenu()){
            System.out.println("Item: " + item.getItemName() + ": ₹" + item.getPrice());
        }

        System.out.println(">>>>User adds biryani and raita to his cart");
        cartService.addItem(deku,pickedRestaurant,biryani);
        cartService.addItem(deku,pickedRestaurant,raita);
        System.out.println("\n>>>>User clicks view cart");
        cartService.printCart(deku);
        System.out.println("\n>>>>User clicks checkout");
        checkoutService.checkoutNow(deku,deku.getCart(), PaymentMode.UPI);

    }
}
