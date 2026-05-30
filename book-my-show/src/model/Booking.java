package model;

import enums.BookingStatus;
import enums.PaymentStatus;
import enums.PaymentType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
public class Booking {
    private final String id;
    private final Show show;
    @Setter
    private PaymentStatus paymentStatus;
    @Setter
    private BookingStatus bookingStatus;
    @Setter
    private PaymentType paymentType;
    private final User user;
    private final Seat seat;

    public Booking(String id, Show show, User user, Seat seat) {
        this.id = id;
        this.show = show;
        this.user = user;
        this.seat = seat;

    }

}
