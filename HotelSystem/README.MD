Hotel Management System (The EmberCast)

A robust, console-based Java application designed to manage hotel operations, including room inventory, guest registration, and booking management. This project was developed in 2024 as part of my Object-Oriented Programming I (OOP1) course during my sophomore year.

🚀 Purpose
The goal of this project was to apply fundamental OOP concepts to a real-world scenario. It simulates the backend logic of a hotel system where rooms can be tracked, guests can be added, and transactions (bookings) can be processed with data validation.

🛠️ OOP Features Implemented
This project serves as a showcase for the following concepts:
Inheritance: Used a base `HotelEntity` class to provide common attributes (like IDs) to subclasses such as `Room` and `Guest`.
Encapsulation: Data is protected using `private` and `protected` access modifiers, with access controlled through public getters and setters.
* **Polymorphism:** Method overriding is utilized in the `displayDetails()` method across different classes to provide specific entity information.
* **Composition:** The `Booking` class composes `Room` and `Guest` objects to create a relationship between entities.

📋 System Functionalities
Room Management: View a list of all rooms (Deluxe, Suite, Standard) and their current availability.
Guest Management: Register new guests into the system.
Booking Engine: Match available rooms with registered guests and update room status in real-time.
Data Validation: Includes a robust input handler (`getIntInput`) to prevent system crashes from invalid user entries.

💻 Technical Stack
Language: Java (JDK 17+)
Paradigm: Object-Oriented Programming
Interface: Command Line Interface (CLI)

📂 Project Structure
`HotelEntity.java` - The parent class for all hotel-related objects.
`Room.java` - Handles room data and availability logic.
`Guest.java` - Manages guest profiles.
`Booking.java` - Links guests to rooms.
`HotelManagement.java` - The main controller and entry point of the application.

## 📸 System Preview

### Main Menu
![Main Menu](screenshots/Main.png)

### Room Inventory
![Rooms](screenshots/Rooms.png)

### Booking Process
![Booking](screenshots/Booking.png)

### Exit Screen
![Exit](screenshots/Exit.png)

---
Created by Siddeeq Muhsen - 2024