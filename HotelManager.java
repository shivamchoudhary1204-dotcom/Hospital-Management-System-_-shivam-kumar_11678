package hotel;

import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.PriorityQueue;

/**
 * Manages room records (LinkedList), fast lookup (HashMap),
 * sorting, and priority-based reservation processing (PriorityQueue).
 */
public class HotelManager {
    private final LinkedList<Room> rooms = new LinkedList<>();
    private final HashMap<Integer, Room> roomIndex = new HashMap<>();
    private final PriorityQueue<Reservation> requestQueue = new PriorityQueue<>();

    /** Adds a room; returns false if the room number already exists. */
    public boolean addRoom(Room room) {
        if (roomIndex.containsKey(room.getRoomNo())) return false;
        rooms.add(room);
        roomIndex.put(room.getRoomNo(), room);
        return true;
    }

    /** O(1) lookup by room number; returns null if not found. */
    public Room searchRoom(int roomNo) {
        return roomIndex.get(roomNo);
    }

    public void displayRooms() {
        if (rooms.isEmpty()) {
            System.out.println("No rooms available in the system.");
            return;
        }
        System.out.printf("%-8s %-12s %-13s %s%n", "Room", "Type", "Price/Night", "Status");
        System.out.println("-------------------------------------------------");
        for (Room r : rooms) r.displayDetails();
    }

    /** Sorts the room list by "number", "type" or "price". */
    public boolean sortRooms(String criteria) {
        Comparator<Room> cmp;
        switch (criteria.toLowerCase()) {
            case "number": cmp = Comparator.comparingInt(Room::getRoomNo); break;
            case "type":   cmp = Comparator.comparing(Room::getType, String.CASE_INSENSITIVE_ORDER)
                                           .thenComparingInt(Room::getRoomNo); break;
            case "price":  cmp = Comparator.comparingDouble(Room::getPrice)
                                           .thenComparingInt(Room::getRoomNo); break;
            default: return false;
        }
        rooms.sort(cmp);
        return true;
    }

    /** Adds a reservation request to the priority queue. */
    public void submitRequest(Reservation reservation) {
        requestQueue.offer(reservation);
    }

    /** Processes the highest-priority pending request. */
    public Reservation processNextRequest() {
        Reservation next = requestQueue.poll();
        if (next == null) {
            System.out.println("No pending reservation requests.");
            return null;
        }
        System.out.println("Processing: " + next);
        next.confirmBooking();
        return next;
    }

    public int pendingRequests() { return requestQueue.size(); }
    public int roomCount()       { return rooms.size(); }
}
