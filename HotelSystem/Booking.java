package Hotel;

public class Booking {
    
    private Room room;
    private Guest guest;

    public Booking(Room room, Guest guest) {
        this.room = room;
        this.guest = guest;
        room.setAvailable(false); 
    }

    public void displayDetails() {
        System.out.println("Booking Details:");
        room.displayDetails(); 
        guest.displayDetails();
    }
}
