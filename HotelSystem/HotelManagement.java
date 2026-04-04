package Hotel;

import java.util.Scanner;

/**
 * Main Controller class for the Hotel Management System.
 * Handles user interaction, room initialization, and manages the lifecycle 
 * of guests and bookings using fixed-size arrays.
 */
public class HotelManagement {

    // System constants for data limits
    private static final int MAX_ROOMS = 3;
    private static final int MAX_GUESTS = 3;
    private static final int MAX_BOOKINGS = 3;

    // Arrays to store system data
    private static Room[] rooms = new Room[MAX_ROOMS];
    private static Guest[] guests = new Guest[MAX_GUESTS];
    private static Booking[] bookings = new Booking[MAX_BOOKINGS];

    // Counters to track the number of records added
    private static int guestCount = 0; 
    private static int bookingCount = 0; 
    
    /**
     * Entry point of the application.
     * Runs the main menu loop and processes user commands.
     */
    public static void main(String[] args) {

        initializeRooms(); 

        Scanner scanner = new Scanner(System.in);
        int choice;

        System.out.println("\n--- Welcome To The EmberCast Hotel ---");
        do {
            // Display Menu Options
            System.out.println();
            System.out.println("1. View Rooms");
            System.out.println("2. Add Guest");
            System.out.println("3. View Guests");
            System.out.println("4. Book a Room");
            System.out.println("5. View Bookings");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            // Validates that the user enters an integer
            choice = getIntInput(scanner, "Please enter a valid number for your choice:");

            switch (choice) {
                case 1:
                    viewRooms();
                    System.out.println("---------------------------------------------------------------------------------");
                    break;
                case 2:
                    addGuest(scanner); 
                    System.out.println("---------------------------------------------------------------------------------");
                    break;
                case 3:
                    viewGuests(); 
                    System.out.println("---------------------------------------------------------------------------------");
                    break;
                case 4:
                    bookRoom(scanner); 
                    System.out.println("---------------------------------------------------------------------------------");
                    break;
                case 5:
                    viewBookings(); 
                    System.out.println("---------------------------------------------------------------------------------");
                    break;
                case 0:
                    System.out.println("Exiting the system...");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 0);
    }

    /**
     * Populates the rooms array with initial data.
     */
    private static void initializeRooms() {
        rooms[0] = new Room("R101", "Deluxe", 150.0);
        rooms[1] = new Room("R102", "Suite", 250.0);
        rooms[2] = new Room("R103", "Standard", 100.0);
    }

    /**
     * Iterates through all rooms and displays their status.
     */
    private static void viewRooms() {
        System.out.println("\n--- Rooms ---");
        for (Room room : rooms) {
            room.displayDetails();
            System.out.println();
        }
    }
    
    /**
     * Registers a new guest if space is available in the array.
     */
    private static void addGuest(Scanner scanner) {
        if (guestCount >= MAX_GUESTS) {
            System.out.println("Guest limit reached. Cannot add more guests.");
            return;
        }

        System.out.println("\n--- Add Guest ---");
        System.out.print("Enter Guest ID: ");
        String guestId = scanner.next();
        scanner.nextLine(); // Consume newline
        System.out.print("Enter Guest Name: ");
        String guestName = scanner.nextLine();

        guests[guestCount++] = new Guest(guestId, guestName);
        System.out.println("Guest successfully added!");
    }

    /**
     * Displays all registered guests.
     */
    private static void viewGuests() {
        if (guestCount == 0) {
            System.out.println("No guests found.");
            return;
        }

        System.out.println("\n--- Guests ---");
        for (int i = 0; i < guestCount; i++) {
            guests[i].displayDetails();
            System.out.println();
        }
    }

    /**
     * Orchestrates the booking process by matching an available room with a guest.
     */
    private static void bookRoom(Scanner scanner) {
        if (bookingCount >= MAX_BOOKINGS) {
            System.out.println("Booking limit reached. Cannot book more rooms.");
            return;
        }

        System.out.println("\n--- Book a Room ---");

        // Filter and show only available rooms
        System.out.println("Available Rooms:");
        for (Room room : rooms) {
            if (room.isAvailable()) {
                room.displayDetails();
                System.out.println();
            }
        }

        System.out.print("Enter Room ID: ");
        String roomId = scanner.next();
        Room selectedRoom = null;

        // Search for the room by ID
        for (Room room : rooms) {
            if (room.getId().equals(roomId) && room.isAvailable()) {
                selectedRoom = room;
                break;
            }
        }

        if (selectedRoom == null) {
            System.out.println("Invalid Room ID or Room is not available.");
            return;
        }

        // Show guest list for selection
        System.out.println("Available Guests:");
        for (int i = 0; i < guestCount; i++) {
            guests[i].displayDetails();
            System.out.println();
        }

        System.out.print("Enter Guest ID: ");
        String guestId = scanner.next();
        Guest selectedGuest = null;

        // Search for the guest by ID
        for (int i = 0; i < guestCount; i++) {
            if (guests[i].getId().equals(guestId)) {
                selectedGuest = guests[i];
                break;
            }
        }

        if (selectedGuest == null) {
            System.out.println("Invalid Guest ID.");
            return;
        }

        // Create the booking and mark the room as taken
        bookings[bookingCount++] = new Booking(selectedRoom, selectedGuest);
        selectedRoom.setAvailable(false); 
        System.out.println("Room successfully booked!");
    }

    /**
     * Displays all processed bookings.
     */
    private static void viewBookings() {
        if (bookingCount == 0) {
            System.out.println("No bookings found.");
            return;
        }

        System.out.println("\n--- Bookings ---");
        for (int i = 0; i < bookingCount; i++) {
            bookings[i].displayDetails();
            System.out.println();
        }
    }

    /**
     * Helper method to handle integer input and prevent crashes on invalid characters.
     */
    private static int getIntInput(Scanner scanner, String errorMessage) {
        int input = -1;
        boolean valid = false;
        while (!valid) {
            try {
                input = scanner.nextInt();
                valid = true;
            } catch (Exception e) {
                System.out.println(errorMessage);
                scanner.next(); // Clear the invalid input
            }
        }
        return input;
    }
}