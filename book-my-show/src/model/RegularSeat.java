package model;

import enums.SeatType;

public class RegularSeat extends Seat{
    public RegularSeat(String id, int price){
        super(id,price);
    }

    @Override
    public SeatType getSeatType() {
        return SeatType.REGULAR;
    }
}
