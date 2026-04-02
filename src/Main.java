import java.util.*;

/**
 * Book My Stay App - Use Case 8
 *
 * Adds booking history and reporting functionality.
 * Demonstrates List (ordered storage) and reporting separation.
 *
 * @version 8.1
 */

// Reservation Class
class Reservation {
    private String guestName;
    private String roomType;
    private String reservationId;

    public Reservation(String guestName, String roomType, String reservationId) {
        this.guestName = guestName;
        this.roomType = roomType;
        this.reservationId = reservationId;
    }

    public String getGuestName() {
        return guestName;
    }

    public String getRoomType() {
        return roomType;
    }

    public String getReservationId() {
        return reservationId;
    }
}

// Booking History (List → ordered storage)
class BookingHistory {

    private List<Reservation> history = new ArrayList<>();

    // Add confirmed booking
    public void addReservation(Reservation r) {
        history.add(r);
    }

    // Get all bookings
    public List<Reservation> getAllReservations() {
        return history;
    }
}

// Reporting Service
class BookingReportService {

    private BookingHistory history;

    public BookingReportService(BookingHistory history) {
        this.history = history;
    }

    // Display all bookings
    public void displayAllBookings() {
        System.out.println("📋 Booking History:\n");

        for (Reservation r : history.getAllReservations()) {
            System.out.println("Reservation ID: " + r.getReservationId());
            System.out.println("Guest: " + r.getGuestName());
            System.out.println("Room Type: " + r.getRoomType());
            System.out.println("--------------------------");
        }
    }

    // Summary report
    public void generateSummary() {
        Map<String, Integer> countMap = new HashMap<>();

        for (Reservation r : history.getAllReservations()) {
            countMap.put(
                    r.getRoomType(),
                    countMap.getOrDefault(r.getRoomType(), 0) + 1
            );
        }

        System.out.println("\n📊 Booking Summary Report:\n");

        for (String type : countMap.keySet()) {
            System.out.println(type + ": " + countMap.get(type) + " bookings");
        }
    }
}

// Main Class
public class Main {

    public static void main(String[] args) {

        System.out.println("=====================================");
        System.out.println("   Book My Stay App - Use Case 8     ");
        System.out.println("=====================================\n");

        // Initialize history
        BookingHistory history = new BookingHistory();

        // Simulate confirmed bookings
        Reservation r1 = new Reservation("Alice", "Single Room", "RES101");
        Reservation r2 = new Reservation("Bob", "Double Room", "RES102");
        Reservation r3 = new Reservation("Charlie", "Single Room", "RES103");

        // Store in history
        history.addReservation(r1);
        history.addReservation(r2);
        history.addReservation(r3);

        // Reporting
        BookingReportService reportService = new BookingReportService(history);

        // Display all bookings
        reportService.displayAllBookings();

        // Generate summary
        reportService.generateSummary();

        System.out.println("\nSystem supports historical tracking ✅");
    }
}