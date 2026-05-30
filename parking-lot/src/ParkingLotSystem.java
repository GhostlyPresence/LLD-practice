import java.time.LocalDateTime;

public class ParkingLotSystem {
    ParkingLot lot;
    FeeStrategy feeStrategy;
    Ticketing ticketing;

    public ParkingLotSystem(FeeStrategy feeStrategy, Ticketing ticketing, int Levels, int spotsPerLevel){
        this.lot = new ParkingLot(5,5);
        this.feeStrategy = feeStrategy;
        this.ticketing = ticketing;
    }

    public boolean isVacant(){
        return lot.getNearestEmptySpot() != null;
    }

    public Ticket park(VehicleType vehicleType){
        Spot spot = lot.getNearestEmptySpot();
        if(spot != null){
            lot.park(spot,vehicleType);
        }

        return new Ticket(spot, LocalDateTime.now());
    }

    public double unPark(Ticket ticket){
        lot.unPark(ticket.getSpot());

        return feeStrategy.getFee(ticket);
    }


}
