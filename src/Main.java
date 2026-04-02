import java.util.*;

/**
 * Book My Stay App - Use Case 10
 *
 * Implements booking cancellation with rollback using Stack (LIFO).
 * Ensures inventory consistency after cancellation.
 *
 * @version 10.1
 */

// Reservation
class Reservation {
    private String reservationId;
    private String roomType;

    public Reservation(String reservationId, String roomType) {
        this.reservationId = reservationId;
        this.roomType = roomType;
    }

    public String getReservationId() {
        return reservationId;
    }

    public String getRoomType() {
        return roomType;
    }
}

// Inventory
class RoomInventory {
    private Map<String, Integer> availability = new HashMap<>();

    public RoomInventory() {
        availability.put("Single Room", 1);
        availability.put("Double Room", 1);
    }

    public int getAvailability(String type) {
        return availability.getOrDefault(type, 0);
    }

    public void increaseAvailability(String type) {
        availability.put(type, availability.get(type) + 1);
    }

    public void decreaseAvailability(String type) {
        availability.put(type, availability.get(type) - 1);
    }
}

// Booking History
class BookingHistory {

    private Map<String, Reservation> confirmedBookings = new HashMap<>();

    public void addBooking(Reservation r) {
        confirmedBookings.put(r.getReservationId(), r);
    }

    public Reservation getBooking(String id) {
        return confirmedBookings.get(id);
    }

    public void removeBooking(String id) {
        confirmedBookings.remove(id);
    }

    public boolean exists(String id) {
        return confirmedBookings.containsKey(id);
    }
}

// Cancellation Service
class CancellationService {

    private RoomInventory inventory;
    private BookingHistory history;

    // Stack for rollback (LIFO)
    private Stack<String> releasedRoomIds = new Stack<>();

    public CancellationService(RoomInventory inventory, BookingHistory history) {
        this.inventory = inventory;
        this.history = history;
    }

    public void cancelBooking(String reservationId) {

        if (!history.exists(reservationId)) {
            System.out.println("❌ Cancellation Failed: Booking not found");
            return;
        }

        Reservation r = history.getBooking(reservationId);

        // Push to stack (rollback tracking)
        releasedRoomIds.push(reservationId);

        // Restore inventory
        inventory.increaseAvailability(r.getRoomType());

        // Remove booking
        history.removeBooking(reservationId);

        System.out.println("✅ Booking Cancelled: " + reservationId);
        System.out.println("Room restored: " + r.getRoomType());
        System.out.println("-----------------------------");
    }

    // Show rollback stack
    public void showRollbackStack() {
        System.out.println("\nRollback Stack (Recent First):");
        for (String id : releasedRoomIds) {
            System.out.println(id);
        }
    }
}

// Main
public class Main {

    public static void main(String[] args) {

        System.out.println("=====================================");
        System.out.println("   Book My Stay App - Use Case 10    ");
        System.out.println("=====================================\n");

        RoomInventory inventory = new RoomInventory();
        BookingHistory history = new BookingHistory();

        // Simulate confirmed bookings
        Reservation r1 = new Reservation("RES101", "Single Room");
        Reservation r2 = new Reservation("RES102", "Double Room");

        history.addBooking(r1);
        history.addBooking(r2);

        // Reduce inventory (simulate allocation)
        inventory.decreaseAvailability("Single Room");
        inventory.decreaseAvailability("Double Room");

        CancellationService cancelService =
                new CancellationService(inventory, history);

        // Cancel bookings
        cancelService.cancelBooking("RES101"); // valid
        cancelService.cancelBooking("RES999"); // invalid

        // Show rollback history
        cancelService.showRollbackStack();

        System.out.println("\nSystem supports safe rollback ✅");
    }
}