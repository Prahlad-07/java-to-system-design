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
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class ParkingLot {
    private final Map<String, ParkingSpot> spotsById = new LinkedHashMap<>();
    private final Map<String, ParkingTicket> activeTickets = new HashMap<>();
    private int nextTicketNumber = 1;

    public ParkingLot(List<ParkingSpot> spots) {
        for (ParkingSpot spot : spots) {
            spotsById.put(spot.getSpotId(), spot);
        }
    }

    public Optional<ParkingTicket> parkVehicle(VehicleInfo vehicle) {
        for (ParkingSpot spot : spotsById.values()) {
            if (spot.park(vehicle)) {
                ParkingTicket ticket = new ParkingTicket(
                        "TICKET-" + nextTicketNumber++,
                        spot.getSpotId(),
                        vehicle.getRegistrationNumber(),
                        LocalDateTime.now()
                );
                activeTickets.put(ticket.getTicketId(), ticket);
                return Optional.of(ticket);
            }
        }
        return Optional.empty();
    }

    public Optional<VehicleInfo> unparkVehicle(String ticketId) {
        ParkingTicket ticket = activeTickets.remove(ticketId);
        if (ticket == null) {
            return Optional.empty();
        }

        ParkingSpot spot = spotsById.get(ticket.getSpotId());
        return Optional.ofNullable(spot.unpark());
    }

    public long availableSpots(VehicleType vehicleType) {
        return spotsById.values().stream()
                .filter(spot -> spot.getSupportedType() == vehicleType)
                .filter(ParkingSpot::isAvailable)
                .count();
    }
}
