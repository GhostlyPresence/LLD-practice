package models;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Getter
@RequiredArgsConstructor
public class Restaurant {
    private final String restaurantId;
    private final String restaurantName;
    private final String location;
    private final List<MenuItem> menu = new ArrayList<>();

    public void addMenuItem(MenuItem menuItem) {
        menu.add(menuItem);
    }
}
