import java.time.LocalDateTime;

public class StandardFeeStrategy implements FeeStrategy{
    @Override
    public double getFee(Ticket ticket) {
        VehicleType vehicleType = ticket.getSpot().getParkedVehicleType();
        LocalDateTime parkingStartTime = ticket.getParkingStartTime();

        LocalDateTime currTime = LocalDateTime.now();

        // based on VT and time diff return fee

        return 10.0;
    }
}
