package Hotel;

/**
 * Represents a specific room in the hotel.
 * Inherits from HotelEntity and adds attributes for pricing, type, and availability.
 */
public class Room extends HotelEntity {
    
    private String type;
    private double price;
    private boolean isAvailable;
    
    /**
     * Initializes a new Room instance.
     * @param id Unique room number/identifier.
     * @param type Category of the room (e.g., Deluxe, Suite).
     * @param price Nightly cost of the room.
     */
    public Room(String id, String type, double price) {
        super(id); // Passes the ID to the HotelEntity constructor
        this.type = type;
        this.price = price;
        this.isAvailable = true; // New rooms are available by default
    }
    
    /**
     * Checks if the room is currently vacant.
     * @return true if available, false if occupied.
     */
    public boolean isAvailable() {
        return isAvailable;
    }
    
    /**
     * Updates the occupancy status of the room.
     * @param available Boolean status to set.
     */
    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    /**
     * Overrides the parent display method to include room-specific info.
     */
    public void displayDetails() {
        super.displayDetails(); // Prints ID from HotelEntity
        System.out.println("Type: " + type); 
        System.out.println("Price: " + price); 
        System.out.println("Available: " + (isAvailable ? "Yes" : "No")); 
    }
}