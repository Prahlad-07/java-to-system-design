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
public class VehicleInfo {
    private final String registrationNumber;
    private final VehicleType vehicleType;

    public VehicleInfo(String registrationNumber, VehicleType vehicleType) {
        this.registrationNumber = registrationNumber;
        this.vehicleType = vehicleType;
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }
    public VehicleType getVehicleType() {
        return vehicleType;
    }
}
