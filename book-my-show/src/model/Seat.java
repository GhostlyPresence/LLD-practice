package model;

import enums.SeatType;

public abstract class Seat {
    private final String id;
    private final int price;

    public Seat(String id, int price){
        this.id = id;
        this.price = price;
    }

    public String getId(){  return this.id; }
    public int getPrice(){ return this.price; }

    public abstract SeatType getSeatType();

}
