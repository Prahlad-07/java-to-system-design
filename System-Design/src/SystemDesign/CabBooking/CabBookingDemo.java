/**
 * @author Prahlad Yadav
 * @version 1.0
 * @since 2026-02-14
 */
package SystemDesign.CabBooking;

/*
 * Topic: Design a cab booking system like Uber or Ola.
 * Problem: Match a rider with the nearest available driver, create a ride, and update driver availability.
 * Core Entities: CabBookingService, Driver, Rider, and Ride.
 * Important 1: Matching logic should stay separate from driver state so the design remains easy to extend.
 * Important 2: In interviews, discuss surge pricing, cancellations, live location tracking, and driver rating as future improvements.
 * Interview Focus: This problem is useful because it combines searching, object state, and service coordination.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class CabBookingDemo {
    public static void main(String[] args) {
        CabBookingService cabBookingService = new CabBookingService();
        cabBookingService.addDriver(new Driver("D1", "Ravi", 4));
        cabBookingService.addDriver(new Driver("D2", "Aman", 10));

        Rider prahlad = new Rider("R1", "Prahlad");

        Ride ride = cabBookingService.requestRide(prahlad, 5, 14)
                .orElseThrow(() -> new IllegalStateException("A driver should have been assigned."));
        System.out.println("Ride booked: " + ride);

        cabBookingService.completeRide(ride);
    }
}

class CabBookingService {
    private final List<Driver> drivers = new ArrayList<>();

    public void addDriver(Driver driver) {
        drivers.add(driver);
    }

    public Optional<Ride> requestRide(Rider rider, int pickupLocation, int dropLocation) {
        Driver bestDriver = null;
        int bestDistance = Integer.MAX_VALUE;

        for (Driver driver : drivers) {
            if (!driver.isAvailable()) {
                continue;
            }
            int distance = Math.abs(driver.getCurrentLocation() - pickupLocation);
            if (distance < bestDistance) {
                bestDistance = distance;
                bestDriver = driver;
            }
        }

        if (bestDriver == null) {
            return Optional.empty();
        }

        bestDriver.assignRide();
        double fare = Math.abs(dropLocation - pickupLocation) * 12.0;
        return Optional.of(new Ride(rider, bestDriver, pickupLocation, dropLocation, fare));
    }

    public void completeRide(Ride ride) {
        ride.driver().completeRide(ride.dropLocation());
        System.out.println("Ride completed for rider " + ride.rider().name() + " by driver " + ride.driver().getName());
    }
}

class  Driver {
    private final String id;
    private final String name;
    private int currentLocation;
    private boolean available = true;

    Driver(String id, String name, int currentLocation) {
        this.id = id;
        this.name = name;
        this.currentLocation = currentLocation;
    }

    public String getName() {
        return name;
    }

    public int getCurrentLocation() {
        return currentLocation;
    }

    public boolean isAvailable() {
        return available;
    }

    public void assignRide() {
        available = false;
    }

    public void completeRide(int dropLocation) {
        currentLocation = dropLocation;
        available = true;
    }

    @Override
    public String toString() {
        return "Driver{"
                + "id='" + id + '\''
                + ", name='" + name + '\''
                + ", currentLocation=" + currentLocation
                + ", available=" + available
                + '}';
    }
}

record Rider(String id, String name) {
}

record Ride(Rider rider, Driver driver, int pickupLocation, int dropLocation, double fare) {
}
