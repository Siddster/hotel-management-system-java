package Hotel;

public class Guest extends HotelEntity {
    
    private String name;

    public Guest(String id, String name) {
        super(id); 
        this.name = name;
    }

    public void displayDetails() {
        super.displayDetails(); 
        System.out.println("Name: " + name); 
    }
}
