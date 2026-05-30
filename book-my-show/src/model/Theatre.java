package model;

import java.util.List;

public class Theatre {
    private final String id;
    private final List<Screen> screens;

    public Theatre(String id, List<Screen> screens){
        this.id = id;
        this.screens = screens;
    }

    public List<Screen> getScreens() {
        return screens;
    }

    public String getId() {
        return id;
    }
}
