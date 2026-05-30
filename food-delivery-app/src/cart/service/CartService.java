package cart.service;

import models.Cart;
import models.MenuItem;
import models.Restaurant;
import models.User;

import java.util.Objects;
import java.util.UUID;

public class CartService {
    public void addItem(User user, Restaurant restaurant, MenuItem menuItem){
        if(user.getCart()==null){
            Cart cart = new Cart(UUID.randomUUID().toString(),restaurant);
            user.setCart(cart);
        }
        else if(!Objects.equals(user.getCart().getRestaurant().getRestaurantId(), restaurant.getRestaurantId())){
            System.out.println("Creating a new cart and replacing the restaurant");
            Cart cart = new Cart(UUID.randomUUID().toString(),restaurant);
            user.setCart(cart);
        }
        user.getCart().addItem(menuItem);
    }
    public void removeItem(User user, Restaurant restaurant, MenuItem menuItem){
        if(user.getCart()==null){
            System.out.println("Cart is empty");
            return;
        }
        user.getCart().removeItem(menuItem);
    }

    public void clearCart(User user){
        if(user.getCart()==null){
            System.out.println("Cart is empty");
            return;
        }
        user.getCart().clear();
    }

    public void printCart(User user){
        System.out.println("\n========================================");
        System.out.println(user.getName() + "'s Cart");

        System.out.println("Items:");
        for (MenuItem item : user.getCart().getItems()) {
            System.out.println(" - " + item.getItemName() + " Price: ₹" + item.getPrice());
        }
        System.out.println("Total Price: ₹" + user.getCart().getTotalPrice());
        System.out.println("========================================");
    }

}
