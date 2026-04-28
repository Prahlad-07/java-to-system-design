/**
 * @author Prahlad Yadav
 * @version 1.0
 * @since 2026-02-14
 */
package SystemDesign.ParkingLot;

/*
 * Topic: Low-level system design in Java.
 * Important 1: Study how classes share responsibility instead of putting all logic into one large class.
 * Important 2: This is where Java basics connect to interview-style design thinking.
 */
public class ParkingSpot {
    private final String spotId;
    private final VehicleType supportedType;
    private VehicleInfo parkedVehicle;

    public ParkingSpot(String spotId, VehicleType supportedType) {
        this.spotId = spotId;
        this.supportedType = supportedType;
    }

    public String getSpotId() {
        return spotId;
    }

    public VehicleType getSupportedType() {
        return supportedType;
    }

    public boolean isAvailable() {
        return parkedVehicle == null;
    }

    public boolean canPark(VehicleInfo vehicle) {
        return supportedType == vehicle.getVehicleType() && isAvailable();
    }

    public boolean park(VehicleInfo vehicle) {
        if (!canPark(vehicle)) {
            return false;
        }
        parkedVehicle = vehicle;
        return true;
    }

    public VehicleInfo unpark() {
        VehicleInfo vehicle = parkedVehicle;
        parkedVehicle = null;
        return vehicle;
    }
}
