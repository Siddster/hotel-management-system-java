package Hotel;

public class Service extends HotelEntity {
    
    private String serviceName;
    private double cost;
    
    public Service(String id, String serviceName, double cost) {
        super(id);
        this.serviceName = serviceName;
        this.cost = cost;
    }

    public void displayDetails() {
        super.displayDetails(); 
        System.out.println("Service: " + serviceName); 
        System.out.println("Cost: " + cost); 
    }
}
