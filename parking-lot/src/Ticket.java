import java.time.LocalDateTime;

public class Ticket {
    private Spot spot;
    private LocalDateTime parkingStartTime;

    public Ticket(Spot spot,LocalDateTime parkingStartTime){
        this.spot = spot;
        this.parkingStartTime = parkingStartTime;
    }

    public LocalDateTime getParkingStartTime() {
        return parkingStartTime;
    }

    public Spot getSpot() {
        return spot;
    }

}
