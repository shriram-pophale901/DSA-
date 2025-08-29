import java.util.*;


public class ConferenceRoomBookingSystem {
    static ArrayList<Room> rooms = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        setupRooms();
        System.out.println("Welcome to the Conference Room Booking System");
        boolean exit = false;

        while (!exit) {
            System.out.println("\n1. List Rooms");
            System.out.println("2. Book a Room");
            System.out.println("3. View Room Bookings");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            String choice = sc.nextLine();

            switch (choice) {
                case "1":
                    listRooms();
                    break;
                case "2":
                    bookRoom();
                    break;
                case "3":
                    showRoomBookings();
                    break;
                case "4":
                    exit = true;
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    static void setupRooms() {
        rooms.add(new Room("A1", 10));
        rooms.add(new Room("B1", 8));
        rooms.add(new Room("C1", 5));
        rooms.add(new Room("D1", 2));
    }

    static void listRooms() {
        System.out.println("\nAvailable Rooms:");
        for (Room r : rooms) {
            System.out.println(r);
        }
    }

    static void bookRoom() {
        System.out.print("Enter Room ID: ");
        String roomId = sc.nextLine().toUpperCase();
        System.out.print("Enter Start Time (HH:MM): ");
        String start = sc.nextLine();
        System.out.print("Enter End Time (HH:MM): ");
        String end = sc.nextLine();

        Room room = getRoomById(roomId);
        if (room != null) {
            if (room.bookRoom(start, end)) {
                System.out.println("Room booked successfully.");
            } else {
                System.out.println("Room not available during this time.");
            }
        } else {
            System.out.println("Invalid Room ID.");
        }
    }

    static void showRoomBookings() {
        System.out.print("Enter Room ID to view bookings: ");
        String roomId = sc.nextLine().toUpperCase();
        Room room = getRoomById(roomId);
        if (room != null) {
            System.out.println("Bookings for Room " + room.roomId + ":");
            room.showBookings();
        } else {
            System.out.println("Invalid Room ID.");
        }
    }

    static Room getRoomById(String id) {
        for (Room r : rooms) {
            if (r.roomId.equalsIgnoreCase(id)) {
                return r;
            }
        }
        return null;
    }
}
class Booking {
    String startTime;
    String endTime;

    Booking(String start, String end) {
        this.startTime = start;
        this.endTime = end;
    }

    boolean overlaps(String newStart, String newEnd) {
        return !(newEnd.compareTo(this.startTime) <= 0 || newStart.compareTo(this.endTime) >= 0);
    }

    public String toString() {
        return startTime + " - " + endTime;
    }
}

class Room {
    String roomId;
    int capacity;
    ArrayList<Booking> bookings;

    Room(String id, int cap) {
        this.roomId = id;
        this.capacity = cap;
        this.bookings = new ArrayList<>();
    }

    boolean isAvailable(String start, String end) {
        for (Booking b : bookings) {
            if (b.overlaps(start, end)) {
                return false;
            }
        }
        return true;
    }

    boolean bookRoom(String start, String end) {
        if (isAvailable(start, end)) {
            bookings.add(new Booking(start, end));
            return true;
        }
        return false;
    }

    void showBookings() {
        if (bookings.isEmpty()) {
            System.out.println("No bookings.");
        } else {
            for (Booking b : bookings) {
                System.out.println(b);
            }
        }
    }

    public String toString() {
        return roomId + " (Capacity " + capacity + ")";
    }
}

