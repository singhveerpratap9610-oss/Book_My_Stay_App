/**
 * Book My Stay App - Use Case 2
 *
 * Demonstrates object-oriented modeling using abstraction,
 * inheritance, and polymorphism for different room types.
 *
 * @author YourName
 * @version 2.1
 */

// Abstract Class
abstract class Room {
    protected String type;
    protected int beds;
    protected double price;

    // Constructor
    public Room(String type, int beds, double price) {
        this.type = type;
        this.beds = beds;
        this.price = price;
    }

    // Method to display room details
    public void displayDetails() {
        System.out.println("Room Type: " + type);
        System.out.println("Beds: " + beds);
        System.out.println("Price per night: ₹" + price);
    }
}

// Single Room
class SingleRoom extends Room {
    public SingleRoom() {
        super("Single Room", 1, 2000);
    }
}

// Double Room
class DoubleRoom extends Room {
    public DoubleRoom() {
        super("Double Room", 2, 3500);
    }
}

// Suite Room
class SuiteRoom extends Room {
    public SuiteRoom() {
        super("Suite Room", 3, 6000);
    }
}

// Main Class
public class Main {

    public static void main(String[] args) {

        System.out.println("=====================================");
        System.out.println("     Welcome to Book My Stay App     ");
        System.out.println("=====================================");
        System.out.println("Version: 2.1\n");

        // Create Room Objects (Polymorphism)
        Room single = new SingleRoom();
        Room doubleroom = new DoubleRoom();
        Room suite = new SuiteRoom();

        // Static Availability (simple variables)
        int singleAvailable = 5;
        int doubleAvailable = 3;
        int suiteAvailable = 2;

        // Display Details
        System.out.println("---- Room Details ----\n");

        single.displayDetails();
        System.out.println("Available Rooms: " + singleAvailable + "\n");

        doubleroom.displayDetails();
        System.out.println("Available Rooms: " + doubleAvailable + "\n");

        suite.displayDetails();
        System.out.println("Available Rooms: " + suiteAvailable + "\n");

        System.out.println("Application executed successfully!");
    }
}