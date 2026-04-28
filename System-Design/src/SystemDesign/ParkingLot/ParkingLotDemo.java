/**
 * @author Prahlad Yadav
 * @version 1.0
 * @since 2026-02-14
 */
package SystemDesign.ParkingLot;

/*
 * Topic: Design a Parking Lot system.
 * Problem: Manage parking spots, vehicle entry, ticket creation, and vehicle exit in a clean object-oriented way.
 * Core Entities: ParkingLot, ParkingSpot, VehicleInfo, ParkingTicket, and VehicleType.
 * Important 1: Keep each class focused on one responsibility so the logic stays easy to change and test.
 * Important 2: In interviews, explain spot allocation strategy, pricing rules, floors, and concurrent booking as future extensions.
 * Interview Focus: This is one of the most common fresher LLD problems because it tests classes, enums, collections, and state changes.
 */
import java.util.List;

public class ParkingLotDemo {
    public static void main(String[] args) {
        ParkingLot parkingLot = new ParkingLot(List.of(
                new ParkingSpot("B-1", VehicleType.BIKE),
                new ParkingSpot("C-1", VehicleType.CAR),
                new ParkingSpot("C-2", VehicleType.CAR),
                new ParkingSpot("T-1", VehicleType.TRUCK)
        ));

        VehicleInfo bike = new VehicleInfo("UP32AB1234", VehicleType.BIKE);
        VehicleInfo car = new VehicleInfo("DL10CD4321", VehicleType.CAR);
        VehicleInfo truck = new VehicleInfo("MH12TR0001", VehicleType.TRUCK);
        VehicleInfo secondTruck = new VehicleInfo("MH12TR0002", VehicleType.TRUCK);

        System.out.println("Available car spots before parking: " + parkingLot.availableSpots(VehicleType.CAR));

        ParkingTicket bikeTicket = parkingLot.parkVehicle(bike)
                .orElseThrow(() -> new IllegalStateException("Bike should get a spot."));
        ParkingTicket carTicket = parkingLot.parkVehicle(car)
                .orElseThrow(() -> new IllegalStateException("Car should get a spot."));
        ParkingTicket truckTicket = parkingLot.parkVehicle(truck)
                .orElseThrow(() -> new IllegalStateException("Truck should get a spot."));

        System.out.println("Bike ticket: " + bikeTicket);
        System.out.println("Car ticket: " + carTicket);
        System.out.println("Truck ticket: " + truckTicket);

        boolean secondTruckParked = parkingLot.parkVehicle(secondTruck).isPresent();
        System.out.println("Second truck parked: " + secondTruckParked);
        System.out.println("Available truck spots now: " + parkingLot.availableSpots(VehicleType.TRUCK));

        parkingLot.unparkVehicle(carTicket.getTicketId())
                .ifPresent(vehicle -> System.out.println("Unparked vehicle: " + vehicle.getRegistrationNumber()));

        System.out.println("Available car spots after unparking: " + parkingLot.availableSpots(VehicleType.CAR));
    }
}
