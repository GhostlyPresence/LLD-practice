package entites;

public class Invoice {
    private final String invoiceId;
    private final String bookingId;
    private final double amount;
    private final Guest guest;

    public Invoice(String invoiceId, String bookingId, double amount, Guest guest) {
        this.invoiceId = invoiceId;
        this.bookingId = bookingId;
        this.amount = amount;
        this.guest = guest;
    }

    public void printInvoice() {
        System.out.println("========================= Invoice =========================");
        System.out.println("Invoice ID: " + invoiceId);
        System.out.println("Guest: " + guest.getGuestName());
        System.out.println("Booking ID: " + bookingId);
        System.out.println("Amount: " + amount);
        System.out.println("===========================================================");

    }
}
