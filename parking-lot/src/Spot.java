public class Spot {
    private String spotId;
    private VehicleType parkedVehicleType;
    private boolean isVacant;


    public String getSpotId() {
        return spotId;
    }

    public void setSpotId(String spotId) {
        this.spotId = spotId;
    }

    public VehicleType getParkedVehicleType() {
        return parkedVehicleType;
    }

    public void setParkedVehicleType(VehicleType parkedVehicleType) {
        this.parkedVehicleType = parkedVehicleType;
    }

    public boolean isVacant() {
        return isVacant;
    }

    public void setVacant(boolean vacant) {
        isVacant = vacant;
    }

    public void makeVacant(){
        setVacant(true);
        setParkedVehicleType(null);
    }


}
