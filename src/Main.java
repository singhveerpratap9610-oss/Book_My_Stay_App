import java.util.*;

/**
 * Book My Stay App - Use Case 11
 *
 * Demonstrates thread-safe booking using synchronization.
 * Prevents race conditions and double booking.
 *
 * @version 11.1
 */

// Reservation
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

// Shared Inventory (CRITICAL RESOURCE)
class RoomInventory {

    private Map<String, Integer> availability = new HashMap<>();

    public RoomInventory() {
        availability.put("Single Room", 1);
    }

    // synchronized → critical section
    public synchronized boolean bookRoom(String type) {

        int available = availability.getOrDefault(type, 0);

        if (available > 0) {
            System.out.println(Thread.currentThread().getName()
                    + " booking room...");

            // simulate delay (race condition risk)
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            availability.put(type, available - 1);

            System.out.println(Thread.currentThread().getName()
                    + " SUCCESS ✅");

            return true;
        } else {
            System.out.println(Thread.currentThread().getName()
                    + " FAILED ❌ (No rooms left)");

            return false;
        }
    }
}

// Booking Task (Thread)
class BookingTask implements Runnable {

    private RoomInventory inventory;
    private Reservation reservation;

    public BookingTask(RoomInventory inventory, Reservation reservation) {
        this.inventory = inventory;
        this.reservation = reservation;
    }

    @Override
    public void run() {
        inventory.bookRoom(reservation.getRoomType());
    }
}

// Main
public class Main {

    public static void main(String[] args) {

        System.out.println("=====================================");
        System.out.println(" Book My Stay App - Use Case 11 ");
        System.out.println("=====================================\n");

        RoomInventory inventory = new RoomInventory();

        // Multiple users (threads)
        Thread t1 = new Thread(
                new BookingTask(inventory, new Reservation("Alice", "Single Room")),
                "User-1"
        );

        Thread t2 = new Thread(
                new BookingTask(inventory, new Reservation("Bob", "Single Room")),
                "User-2"
        );

        Thread t3 = new Thread(
                new BookingTask(inventory, new Reservation("Charlie", "Single Room")),
                "User-3"
        );

        // Start threads (simultaneous booking)
        t1.start();
        t2.start();
        t3.start();

        // Wait for all threads
        try {
            t1.join();
            t2.join();
            t3.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("\nAll booking attempts completed safely ✅");
    }
}