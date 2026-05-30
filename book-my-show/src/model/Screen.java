package model;

import java.util.List;

public class Screen {
    private final String id;
    private final List<Seat> seats;

    public Screen(String id, List<Seat> seats){
        this.id = id;
        this.seats = seats;
    }

    public String getId() {
        return this.id;
    }

    public List<Seat> getSeats(){
        return this.seats;
    }
}
