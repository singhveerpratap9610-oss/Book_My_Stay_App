import java.util.*;

/**
 * Book My Stay App - Use Case 9
 *
 * Adds validation and error handling using custom exceptions.
 * Ensures system stability and prevents invalid operations.
 *
 * @version 9.1
 */

// Custom Exception
class InvalidBookingException extends Exception {
    public InvalidBookingException(String message) {
        super(message);
    }
}

// Reservation Class
class Reservation {
    private String guestName;
    private String roomType;

    public Reservation(String guestName, String roomType) {
        this.guestName = guestName;
        this.roomType = roomType;
    }

    public String getGuestName() {
        return guestName;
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
        return availability.getOrDefault(type, -1);
    }

    public void reduceAvailability(String type) throws InvalidBookingException {
        int current = getAvailability(type);

        if (current <= 0) {
            throw new InvalidBookingException("No rooms available for: " + type);
        }

        availability.put(type, current - 1);
    }

    public boolean isValidRoomType(String type) {
        return availability.containsKey(type);
    }
}

// Validator
class BookingValidator {

    public static void validate(Reservation r, RoomInventory inventory)
            throws InvalidBookingException {

        if (r.getGuestName() == null || r.getGuestName().isEmpty()) {
            throw new InvalidBookingException("Guest name cannot be empty.");
        }

        if (!inventory.isValidRoomType(r.getRoomType())) {
            throw new InvalidBookingException("Invalid room type: " + r.getRoomType());
        }

        if (inventory.getAvailability(r.getRoomType()) <= 0) {
            throw new InvalidBookingException("Room not available: " + r.getRoomType());
        }
    }
}

// Booking Service
class BookingService {

    private RoomInventory inventory;

    public BookingService(RoomInventory inventory) {
        this.inventory = inventory;
    }

    public void processBooking(Reservation r) {

        try {
            // VALIDATION (Fail Fast)
            BookingValidator.validate(r, inventory);

            // Allocation (safe)
            inventory.reduceAvailability(r.getRoomType());

            System.out.println("✅ Booking Successful for " + r.getGuestName());
            System.out.println("Room Type: " + r.getRoomType());
            System.out.println("----------------------------");

        } catch (InvalidBookingException e) {
            // Graceful failure
            System.out.println("❌ Booking Failed: " + e.getMessage());
            System.out.println("----------------------------");
        }
    }
}

// Main Class
public class Main {

    public static void main(String[] args) {

        System.out.println("=====================================");
        System.out.println("   Book My Stay App - Use Case 9     ");
        System.out.println("=====================================\n");

        RoomInventory inventory = new RoomInventory();
        BookingService service = new BookingService(inventory);

        // Test cases
        Reservation r1 = new Reservation("Alice", "Single Room"); // valid
        Reservation r2 = new Reservation("Bob", "Single Room");   // no availability
        Reservation r3 = new Reservation("", "Double Room");      // invalid name
        Reservation r4 = new Reservation("Charlie", "Suite Room"); // invalid type

        service.processBooking(r1);
        service.processBooking(r2);
        service.processBooking(r3);
        service.processBooking(r4);

        System.out.println("\nSystem handled errors gracefully ✅");
    }
}