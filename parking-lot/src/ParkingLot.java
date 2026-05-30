import java.util.Collections;
import java.util.List;

public class ParkingLot {
    private List<Level> levels;

    public ParkingLot(int levels, int spotPerLevel){
        this.levels = Collections.nCopies(levels, new Level(spotPerLevel));
    }

    public Spot getNearestEmptySpot() {
        for(Level level : levels){
            if(level.getFirstVacantSpot() != null)
                return level.getFirstVacantSpot();
        }
        return null;
    }

    public void park(Spot spot,VehicleType vehicleType){
        List<String> levelAndSpot = List.of(spot.getSpotId().split("~"));

        int levelId = Integer.parseInt(levelAndSpot.get(0));
        int spotId = Integer.parseInt(levelAndSpot.get(1));

        Level level = levels.get(levelId);
        level.park(spotId,vehicleType);
    }

    public void unPark(Spot spot){
        List<String> levelAndSpot = List.of(spot.getSpotId().split("~"));

        int levelId = Integer.parseInt(levelAndSpot.get(0));
        int spotId = Integer.parseInt(levelAndSpot.get(1));

        Level level = levels.get(levelId);
        level.unpark(spotId);
    }

}



