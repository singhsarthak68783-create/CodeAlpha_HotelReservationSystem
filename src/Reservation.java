public class Reservation {
    private String customerName;
    private Room room;
    private double amountPaid;

    public Reservation(String customerName, Room room, double amountPaid) {
        this.customerName = customerName;
        this.room = room;
        this.amountPaid = amountPaid;
    }

    public Room getRoom() { return room; }

    @Override
    public String toString() {
        return "Reservation for " + customerName + " | " + room + " | Paid: ₹" + amountPaid;
    }
}
