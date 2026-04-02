import java.io.*;
import java.util.*;

/**
 * Book My Stay App - Use Case 12
 *
 * Demonstrates persistence using serialization.
 * Saves and restores system state (inventory + bookings).
 *
 * @version 12.1
 */

// Reservation (Serializable)
class Reservation implements Serializable {
    private static final long serialVersionUID = 1L;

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

// Inventory (Serializable)
class RoomInventory implements Serializable {
    private static final long serialVersionUID = 1L;

    private Map<String, Integer> availability = new HashMap<>();

    public RoomInventory() {
        availability.put("Single Room", 2);
        availability.put("Double Room", 1);
    }

    public Map<String, Integer> getAvailability() {
        return availability;
    }
}

// Wrapper class for full system state
class SystemState implements Serializable {
    private static final long serialVersionUID = 1L;

    List<Reservation> bookings;
    RoomInventory inventory;

    public SystemState(List<Reservation> bookings, RoomInventory inventory) {
        this.bookings = bookings;
        this.inventory = inventory;
    }
}

// Persistence Service
class PersistenceService {

    private static final String FILE_NAME = "system_state.dat";

    // Save state
    public static void save(SystemState state) {
        try (ObjectOutputStream out =
                     new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {

            out.writeObject(state);
            System.out.println("💾 System state saved successfully.");

        } catch (IOException e) {
            System.out.println("❌ Error saving state: " + e.getMessage());
        }
    }

    // Load state
    public static SystemState load() {
        try (ObjectInputStream in =
                     new ObjectInputStream(new FileInputStream(FILE_NAME))) {

            System.out.println("📂 Loading saved state...");
            return (SystemState) in.readObject();

        } catch (Exception e) {
            System.out.println("⚠️ No previous state found. Starting fresh.");
            return null;
        }
    }
}

// Main
public class Main {

    public static void main(String[] args) {

        System.out.println("=====================================");
        System.out.println(" Book My Stay App - Use Case 12 ");
        System.out.println("=====================================\n");

        // Try to load previous state
        SystemState state = PersistenceService.load();

        List<Reservation> bookings;
        RoomInventory inventory;

        if (state != null) {
            bookings = state.bookings;
            inventory = state.inventory;

            System.out.println("✅ System recovered successfully!\n");

        } else {
            // Fresh start
            bookings = new ArrayList<>();
            inventory = new RoomInventory();
        }

        // Simulate booking
        Reservation r1 = new Reservation("RES201", "Single Room");
        bookings.add(r1);

        System.out.println("New booking added: " + r1.getReservationId());

        // Save state before shutdown
        PersistenceService.save(new SystemState(bookings, inventory));

        System.out.println("\nRestart app to see recovery 🔁");
    }
}