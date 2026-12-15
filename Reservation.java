package hotel;

/**
 * Represents a guest's booking request for a room.
 * Natural ordering is by priority (1 = highest), then by arrival order (FIFO),
 * so it can be used directly inside a PriorityQueue.
 */
public class Reservation implements Comparable<Reservation> {
    private static long sequenceCounter = 0;

    private final String guestName;
    private final Room room;
    private final int nights;
    private final int priority;      // 1 = VIP, 2 = Member, 3 = Regular
    private final long sequence;     // tie-breaker: earlier request first

    public Reservation(String guestName, Room room, int nights, int priority) {
        if (guestName == null || guestName.isBlank())
            throw new IllegalArgumentException("Guest name is required.");
        if (nights <= 0) throw new IllegalArgumentException("Nights must be at least 1.");
        this.guestName = guestName;
        this.room = room;
        this.nights = nights;
        this.priority = priority;
        this.sequence = sequenceCounter++;
    }

    public String getGuestName() { return guestName; }
    public Room getRoom()        { return room; }
    public int getNights()       { return nights; }
    public int getPriority()     { return priority; }

    /** Total room charge = price per night x number of nights. */
    public double calculateBill() {
        return room.getPrice() * nights;
    }

    /**
     * Confirms the booking and marks the room as booked.
     * @return true if confirmed, false if the room was already booked.
     */
    public boolean confirmBooking() {
        if (!room.isAvailable()) {
            System.out.println("Booking failed: Room " + room.getRoomNo() + " is already booked.");
            return false;
        }
        room.setAvailable(false);
        System.out.println("Booking confirmed for " + guestName);
        System.out.printf("Total bill: Rs.%.0f%n", calculateBill());
        System.out.println("Room availability: Booked");
        return true;
    }

    @Override
    public int compareTo(Reservation other) {
        int byPriority = Integer.compare(this.priority, other.priority);
        return byPriority != 0 ? byPriority : Long.compare(this.sequence, other.sequence);
    }

    @Override
    public String toString() {
        return String.format("%s -> Room %d for %d night(s) [priority %d]",
                guestName, room.getRoomNo(), nights, priority);
    }
}
