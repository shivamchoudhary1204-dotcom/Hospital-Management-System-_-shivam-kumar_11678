package hotel;

import java.util.Scanner;

/**
 * Console entry point for the Hotel Management System.
 */
public class Main {

    private static final Scanner in = new Scanner(System.in);

    public static void main(String[] args) {
        HotelManager manager = new HotelManager();
        seedSampleRooms(manager);

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Enter choice: ");
            System.out.println();
            switch (choice) {
                case 1: addRoom(manager); break;
                case 2: searchRoom(manager); break;
                case 3: manager.displayRooms(); break;
                case 4: sortRooms(manager); break;
                case 5: createRequest(manager); break;
                case 6: manager.processNextRequest(); break;
                case 0: running = false; System.out.println("Thank you. Goodbye!"); break;
                default: System.out.println("Invalid choice. Please try again.");
            }
            System.out.println();
        }
    }

    private static void printMenu() {
        System.out.println("===== HOTEL MANAGEMENT SYSTEM =====");
        System.out.println("1. Add room");
        System.out.println("2. Search room by number");
        System.out.println("3. Display all rooms");
        System.out.println("4. Sort rooms (number / type / price)");
        System.out.println("5. Create reservation request");
        System.out.println("6. Process next reservation (by priority)");
        System.out.println("0. Exit");
    }

    private static void seedSampleRooms(HotelManager m) {
        m.addRoom(new Room(101, "Standard", 1500, true));
        m.addRoom(new Room(205, "Deluxe", 2500, true));
        m.addRoom(new Room(310, "Suite", 4500, true));
        m.addRoom(new Room(102, "Standard", 1500, true));
    }

    private static void addRoom(HotelManager m) {
        try {
            int no = readInt("Room number: ");
            String type = readLine("Type (Standard/Deluxe/Suite): ");
            double price = readDouble("Price per night (Rs.): ");
            System.out.println(m.addRoom(new Room(no, type, price, true))
                    ? "Room added successfully." : "Room number already exists.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void searchRoom(HotelManager m) {
        Room r = m.searchRoom(readInt("Room number: "));
        if (r == null) { System.out.println("Room not found."); return; }
        System.out.println("Room found: " + r.getRoomNo() + " - " + r.getType());
        r.displayDetails();
    }

    private static void sortRooms(HotelManager m) {
        String by = readLine("Sort by (number/type/price): ");
        if (m.sortRooms(by)) { System.out.println("Rooms sorted by " + by + "."); m.displayRooms(); }
        else System.out.println("Unknown sort criteria.");
    }

    private static void createRequest(HotelManager m) {
        Room r = m.searchRoom(readInt("Room number: "));
        if (r == null) { System.out.println("Room not found."); return; }
        if (!r.isAvailable()) { System.out.println("Room is already booked."); return; }
        try {
            String guest = readLine("Guest name: ");
            int nights = readInt("Number of nights: ");
            int p = readInt("Priority (1=VIP, 2=Member, 3=Regular): ");
            if (p < 1 || p > 3) { System.out.println("Priority must be 1, 2 or 3."); return; }
            m.submitRequest(new Reservation(guest, r, nights, p));
            System.out.println("Request queued. Pending requests: " + m.pendingRequests());
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ---------- input helpers (re-prompt on invalid input) ----------
    private static String readLine(String prompt) {
        System.out.print(prompt);
        return in.nextLine().trim();
    }

    private static int readInt(String prompt) {
        while (true) {
            try { return Integer.parseInt(readLine(prompt)); }
            catch (NumberFormatException e) { System.out.println("Please enter a valid whole number."); }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            try { return Double.parseDouble(readLine(prompt)); }
            catch (NumberFormatException e) { System.out.println("Please enter a valid number."); }
        }
    }
}
