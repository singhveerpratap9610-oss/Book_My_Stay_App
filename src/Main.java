import java.util.LinkedList;
import java.util.Queue;

/**
 * Book My Stay App - Use Case 5
 *
 * Demonstrates booking request handling using Queue (FIFO).
 * Ensures fair request ordering without modifying inventory.
 *
 * @author YourName
 * @version 5.1
 */

// Reservation Class (Represents booking request)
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

    public void display() {
        System.out.println("Guest: " + guestName + " | Requested Room: " + roomType);
    }
}

// Booking Queue Class
class BookingRequestQueue {

    private Queue<Reservation> queue;

    public BookingRequestQueue() {
        queue = new LinkedList<>();
    }

    // Add request (enqueue)
    public void addRequest(Reservation reservation) {
        queue.add(reservation);
        System.out.println("Request added for " + reservation.getGuestName());
    }

    // Display all requests
    public void displayQueue() {
        System.out.println("\n---- Booking Request Queue (FIFO Order) ----\n");

        for (Reservation r : queue) {
            r.display();
        }
    }
}

// Main Class
public class Main {

    public static void main(String[] args) {

        System.out.println("=====================================");
        System.out.println("     Welcome to Book My Stay App     ");
        System.out.println("=====================================");
        System.out.println("Version: 5.1\n");

        // Initialize booking queue
        BookingRequestQueue bookingQueue = new BookingRequestQueue();

        // Simulate booking requests (arrival order matters)
        bookingQueue.addRequest(new Reservation("Alice", "Single Room"));
        bookingQueue.addRequest(new Reservation("Bob", "Double Room"));
        bookingQueue.addRequest(new Reservation("Charlie", "Suite Room"));
        bookingQueue.addRequest(new Reservation("David", "Single Room"));

        // Display queue (FIFO)
        bookingQueue.displayQueue();

        System.out.println("\nAll requests stored successfully (No allocation yet).");
    }
}