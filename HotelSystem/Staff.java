package Hotel;

public class Staff extends HotelEntity {
    
    private String name;
    private String role;
    
    public Staff(String id, String name, String role) {
        super(id); 
        this.name = name;
        this.role = role;
    }

    public void displayDetails() {
        super.displayDetails(); 
        System.out.println("Name: " + name);
        System.out.println("Role: " + role); 
    }
}
