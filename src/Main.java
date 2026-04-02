import java.util.*;

/**
 * Book My Stay App - Use Case 7
 *
 * Adds optional services to reservations without modifying booking logic.
 * Demonstrates Map + List relationship and cost aggregation.
 *
 * @version 7.1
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

// Service Class (Add-On)
class Service {
    private String name;
    private double price;

    public Service(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public double getPrice() {
        return price;
    }

    public String getName() {
        return name;
    }
}

// Add-On Service Manager
class AddOnServiceManager {

    // Map<ReservationID, List of Services>
    private Map<String, List<Service>> serviceMap = new HashMap<>();

    // Add service to reservation
    public void addService(String reservationId, Service service) {
        serviceMap.putIfAbsent(reservationId, new ArrayList<>());
        serviceMap.get(reservationId).add(service);
    }

    // Calculate total cost
    public double calculateTotalCost(String reservationId) {
        double total = 0;

        List<Service> services = serviceMap.get(reservationId);

        if (services != null) {
            for (Service s : services) {
                total += s.getPrice();
            }
        }

        return total;
    }

    // Display services
    public void displayServices(String reservationId) {
        List<Service> services = serviceMap.get(reservationId);

        if (services == null || services.isEmpty()) {
            System.out.println("No add-on services selected.");
            return;
        }

        System.out.println("Selected Services:");
        for (Service s : services) {
            System.out.println("- " + s.getName() + " ($" + s.getPrice() + ")");
        }
    }
}

// Main Class
public class Main {

    public static void main(String[] args) {

        System.out.println("=====================================");
        System.out.println("     Book My Stay App - Use Case 7   ");
        System.out.println("=====================================\n");

        // Create reservation (already confirmed booking)
        Reservation r1 = new Reservation("Alice", "Single Room", "RES101");

        // Initialize service manager
        AddOnServiceManager manager = new AddOnServiceManager();

        // Add services
        manager.addService(r1.getReservationId(), new Service("Breakfast", 20));
        manager.addService(r1.getReservationId(), new Service("Airport Pickup", 50));
        manager.addService(r1.getReservationId(), new Service("Spa Access", 30));

        // Display services
        System.out.println("Guest: " + r1.getGuestName());
        System.out.println("Reservation ID: " + r1.getReservationId());
        System.out.println("Room Type: " + r1.getRoomType());
        System.out.println();

        manager.displayServices(r1.getReservationId());

        // Total cost
        double total = manager.calculateTotalCost(r1.getReservationId());

        System.out.println("\nTotal Add-On Cost: $" + total);

        System.out.println("\nBooking core remains unchanged ✅");
    }
}