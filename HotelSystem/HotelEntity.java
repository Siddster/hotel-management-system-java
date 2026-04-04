package Hotel;

/**
 * Base class representing a generic entity within the Hotel Management System.
 * Provides common attributes like ID and shared functionality for displaying details.
 */
public class HotelEntity {  
    
    // Protected access allows subclasses like Room and Guest to access the ID directly
    protected String id;
    
    /**
     * Constructor for HotelEntity.
     * @param id The unique identifier for the entity.
     */
    public HotelEntity(String id) {
        this.id = id;
    }
    
    /**
     * @return The unique ID of the entity.
     */
    public String getId() {
        return id;
    }

    /**
     * Prints the common details of the entity to the console.
     */
    public void displayDetails() {
        System.out.println("ID: " + id);
    }
}