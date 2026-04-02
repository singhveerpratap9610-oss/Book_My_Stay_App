import java.util.*;

/**
 * Book My Stay App - Use Case 6
 *
 * Demonstrates reservation confirmation and safe room allocation.
 * Prevents double booking using Set and maintains inventory consistency.
 *
 * @author YourName
 * @version 6.1
 */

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

// Booking Queue
class BookingRequestQueue {
    private Queue<Reservation> queue = new LinkedList<>();

    public void addRequest(Reservation r) {
        queue.add(r);
    }

    public Reservation getNextRequest() {
        return queue.poll(); // FIFO
    }

    public boolean isEmpty() {
        return queue.isEmpty();
    }
}

// Inventory Service
class RoomInventory {
    private Map<String, Integer> availability = new HashMap<>();

    public RoomInventory() {
        availability.put("Single Room", 2);
        availability.put("Double Room", 1);
        availability.put("Suite Room", 1);
    }

    public int getAvailability(String type) {
        return availability.getOrDefault(type, 0);
    }

    public void reduceAvailability(String type) {
        availability.put(type, availability.get(type) - 1);
    }
}

// Booking Service (CORE LOGIC)
class BookingService {

    private RoomInventory inventory;

    // Track allocated rooms
    private Map<String, Set<String>> allocatedRooms = new HashMap<>();

    // Global unique IDs
    private Set<String> usedRoomIds = new HashSet<>();

    public BookingService(RoomInventory inventory) {
        this.inventory = inventory;
    }

    // Generate unique room ID
    private String generateRoomId(String roomType) {
        String id;
        do {
            id = roomType.substring(0, 2).toUpperCase() + new Random().nextInt(1000);
        } while (usedRoomIds.contains(id));

        usedRoomIds.add(id);
        return id;
    }

    // Process booking request
    public void processReservation(Reservation r) {

        String type = r.getRoomType();

        if (inventory.getAvailability(type) > 0) {

            String roomId = generateRoomId(type);

            // Store allocation
            allocatedRooms.putIfAbsent(type, new HashSet<>());
            allocatedRooms.get(type).add(roomId);

            // Reduce inventory (IMPORTANT)
            inventory.reduceAvailability(type);

            System.out.println("Booking Confirmed!");
            System.out.println("Guest: " + r.getGuestName());
            System.out.println("Room Type: " + type);
            System.out.println("Room ID: " + roomId);
            System.out.println("---------------------------");

        } else {
            System.out.println("Booking Failed for " + r.getGuestName() + " (No rooms available)");
        }
    }
}

// Main Class
public class Main {

    public static void main(String[] args) {

        System.out.println("=====================================");
        System.out.println("     Welcome to Book My Stay App     ");
        System.out.println("=====================================");
        System.out.println("Version: 6.1\n");

        // Initialize components
        BookingRequestQueue queue = new BookingRequestQueue();
        RoomInventory inventory = new RoomInventory();
        BookingService service = new BookingService(inventory);

        // Add requests (FIFO)
        queue.addRequest(new Reservation("Alice", "Single Room"));
        queue.addRequest(new Reservation("Bob", "Single Room"));
        queue.addRequest(new Reservation("Charlie", "Single Room")); // should fail
        queue.addRequest(new Reservation("David", "Suite Room"));

        // Process queue
        while (!queue.isEmpty()) {
            Reservation r = queue.getNextRequest();
            service.processReservation(r);
        }

        System.out.println("\nAll bookings processed.");
    }
}