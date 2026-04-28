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

public class ParkingTicket {
    private final String ticketId;
    private final String spotId;
    private final String registrationNumber;
    private final LocalDateTime entryTime;

    public ParkingTicket(String ticketId, String spotId, String registrationNumber, LocalDateTime entryTime) {
        this.ticketId = ticketId;
        this.spotId = spotId;
        this.registrationNumber = registrationNumber;
        this.entryTime = entryTime;
    }

    public String getTicketId() {
        return ticketId;
    }

    public String getSpotId() {
        return spotId;
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public LocalDateTime getEntryTime() {
        return entryTime;
    }

    @Override
    public String toString() {
        return "ParkingTicket{"
                + "ticketId='" + ticketId + '\''
                + ", spotId='" + spotId + '\''
                + ", registrationNumber='" + registrationNumber + '\''
                + ", entryTime=" + entryTime
                + '}';
    }
}
