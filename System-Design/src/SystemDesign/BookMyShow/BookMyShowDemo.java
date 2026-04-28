/**
 * @author Prahlad Yadav
 * @version 1.0
 * @since 2026-02-14
 */
package SystemDesign.BookMyShow;

/*
 * Topic: Design a movie ticket booking system like BookMyShow.
 * Problem: Manage shows, seats, booking requests, and seat availability in a simple theater flow.
 * Core Entities: MovieShow, Seat, BookingService, and Booking.
 * Important 1: Seat availability must be checked before confirmation, otherwise duplicate booking becomes possible.
 * Important 2: In interviews, discuss seat locking, payment timeout, cancellation, and multiple theaters or cities.
 * Interview Focus: This problem is common because it checks inventory allocation and transactional thinking.
 */
import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class BookMyShowDemo {
    public static void main(String[] args) {
        MovieShow show = new MovieShow("SHOW-101", "Interstellar", LocalDateTime.of(2026, 5, 3, 18, 0));
        show.addSeat(new Seat("A1", 250));
        show.addSeat(new Seat("A2", 250));
        show.addSeat(new Seat("B1", 180));

        BookingService bookingService = new BookingService();
        bookingService.bookSeats(show, "Prahlad", List.of("A1", "A2"))
                .ifPresent(booking -> System.out.println("Confirmed booking: " + booking));

        boolean duplicateBookingWorked = bookingService.bookSeats(show, "Sonal", List.of("A1")).isPresent();
        System.out.println("Duplicate booking success: " + duplicateBookingWorked);
    }
}

class BookingService {
    public Optional<Booking> bookSeats(MovieShow show, String customerName, List<String> seatIds) {
        int totalAmount = 0;

        for (String seatId : seatIds) {
            Seat seat = show.findSeat(seatId);
            if (seat == null || seat.isBooked()) {
                return Optional.empty();
            }
            totalAmount += seat.getPrice();
        }

        for (String seatId : seatIds) {
            show.findSeat(seatId).markBooked();
        }

        return Optional.of(new Booking(show.getShowId(), customerName, seatIds, totalAmount));
    }
}

class MovieShow {
    private final String showId;
    private final String movieName;
    private final LocalDateTime startTime;
    private final Map<String, Seat> seatsById = new LinkedHashMap<>();

    MovieShow(String showId, String movieName, LocalDateTime startTime) {
        this.showId = showId;
        this.movieName = movieName;
        this.startTime = startTime;
    }

    public void addSeat(Seat seat) {
        seatsById.put(seat.getSeatId(), seat);
    }

    public Seat findSeat(String seatId) {
        return seatsById.get(seatId);
    }

    public String getShowId() {
        return showId;
    }
}

class Seat {
    private final String seatId;
    private final int price;
    private boolean booked;

    Seat(String seatId, int price) {
        this.seatId = seatId;
        this.price = price;
    }

    public String getSeatId() {
        return seatId;
    }

    public int getPrice() {
        return price;
    }

    public boolean isBooked() {
        return booked;
    }

    public void markBooked() {
        booked = true;
    }
}

record Booking(String showId, String customerName, List<String> seatIds, int totalAmount) {
}
