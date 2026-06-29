import java.io.*;
import java.util.*;

public class HotelReservationSystem {
    private List<Room> rooms = new ArrayList<>();
    private List<Reservation> reservations = new ArrayList<>();

    public HotelReservationSystem() {
        rooms.add(new Room(101, "Standard"));
        rooms.add(new Room(102, "Deluxe"));
        rooms.add(new Room(103, "Suite"));
    }

    public void showAvailableRooms() {
        System.out.println("\nAvailable Rooms:");
        for (Room r : rooms) {
            if (!r.isBooked()) System.out.println(r);
        }
    }

    public void makeReservation(String name, int roomNumber, double payment) {
        for (Room r : rooms) {
            if (r.getRoomNumber() == roomNumber && !r.isBooked()) {
                r.bookRoom();
                reservations.add(new Reservation(name, r, payment));
                System.out.println("✅ Booking successful for " + name);
                saveData();
                return;
            }
        }
        System.out.println("❌ Room not available or invalid number.");
    }

    public void cancelReservation(String name) {
        Iterator<Reservation> it = reservations.iterator();
        while (it.hasNext()) {
            Reservation res = it.next();
            if (res.toString().contains(name)) {
                res.getRoom().cancelBooking();
                it.remove();
                System.out.println("🗑️ Reservation cancelled for " + name);
                saveData();
                return;
            }
        }
        System.out.println("❌ No reservation found for " + name);
    }

    public void viewReservations() {
        System.out.println("\nCurrent Reservations:");
        for (Reservation r : reservations) System.out.println(r);
    }

    private void saveData() {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("hotelData.ser"))) {
            out.writeObject(reservations);
        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }
}

