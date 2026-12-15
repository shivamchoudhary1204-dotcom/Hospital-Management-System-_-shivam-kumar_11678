package hotel;

/**
 * Represents a single hotel room.
 */
public class Room {
    private final int roomNo;
    private final String type;
    private final double price;      // price per night in INR
    private boolean available;

    public Room(int roomNo, String type, double price, boolean available) {
        if (roomNo <= 0) throw new IllegalArgumentException("Room number must be positive.");
        if (price < 0) throw new IllegalArgumentException("Price cannot be negative.");
        this.roomNo = roomNo;
        this.type = type;
        this.price = price;
        this.available = available;
    }

    public int getRoomNo()        { return roomNo; }
    public String getType()       { return type; }
    public double getPrice()      { return price; }
    public boolean isAvailable()  { return available; }
    public void setAvailable(boolean available) { this.available = available; }

    public void displayDetails() {
        System.out.printf("%-8d %-12s Rs.%-10.2f %s%n",
                roomNo, type, price, available ? "Available" : "Booked");
    }
}
