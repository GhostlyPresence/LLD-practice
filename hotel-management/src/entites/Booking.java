package entites;

import enums.BookingStatus;
import enums.PaymentStatus;
import enums.PaymentType;

public class Booking {
    private final String bookingId;
    private final Room room;
    private final Guest guest;
    private BookingStatus bookingStatus;
    private PaymentStatus paymentStatus;
    private PaymentType paymentType;
    private final Invoice invoice;

    public Booking(String bookingId, Room room, Guest guest, Invoice invoice) {
        this.bookingId = bookingId;
        this.room = room;
        this.guest = guest;
        this.invoice = invoice;
    }

    public BookingStatus getBookingStatus() {
        return bookingStatus;
    }

    public void setBookingStatus(BookingStatus bookingStatus) {
        this.bookingStatus = bookingStatus;
    }

    public PaymentType getPaymentType() {
        return paymentType;
    }

    public void setPaymentType(PaymentType paymentType) {
        this.paymentType = paymentType;
    }

    public PaymentStatus getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(PaymentStatus paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    public String getBookingId() {
        return bookingId;
    }

    public Room getRoom() {
        return room;
    }

    public Guest getGuest() {
        return guest;
    }


    public Invoice getInvoice() {
        return invoice;
    }



}
