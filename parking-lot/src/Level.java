import java.util.Collections;
import java.util.List;

public class Level {
    List<Spot> spots;

    public Level(int spots){
        this.spots = Collections.nCopies(spots, new Spot());
    }

    public Spot getFirstVacantSpot() {
        return spots.stream()
                .filter(Spot::isVacant)
                .findFirst()
                .orElse(null);

    }

    public void park(int spotId,VehicleType vehicleType){
        spots.get(spotId).setVacant(false);
        spots.get(spotId).setParkedVehicleType(vehicleType);
    }

    public void unpark(int spotId){
        spots.get(spotId).makeVacant();
    }
}
