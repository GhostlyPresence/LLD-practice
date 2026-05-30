package models;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@RequiredArgsConstructor
public class Cart {
    private final String cartId;
    private final List<MenuItem> items = new ArrayList<>();
    private final Restaurant restaurant;

    public boolean isEmpty(){
        return items.isEmpty();
    }

    public void addItem(MenuItem item){
        items.add(item);
    }
    public void removeItem(MenuItem item){
        items.remove(item);
    }

    public double getTotalPrice(){
        return items.stream().mapToDouble(MenuItem::getPrice).sum();
    }

    public void clear(){
        items.clear();
    }

}
