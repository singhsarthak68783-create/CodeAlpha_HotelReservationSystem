import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HotelReservationSystem hotel = new HotelReservationSystem();

        while (true) {
            System.out.println("\n--- HOTEL MENU ---");
            System.out.println("1. View Available Rooms");
            System.out.println("2. Make Reservation");
            System.out.println("3. Cancel Reservation");
            System.out.println("4. View Reservations");
            System.out.println("5. Exit");
            System.out.print("Choose option: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> hotel.showAvailableRooms();
                case 2 -> {
                    System.out.print("Enter your name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter room number: ");
                    int roomNo = sc.nextInt();
                    System.out.print("Enter payment amount: ₹");
                    double pay = sc.nextDouble();
                    hotel.makeReservation(name, roomNo, pay);
                }
                case 3 -> {
                    System.out.print("Enter your name to cancel: ");
                    String name = sc.nextLine();
                    hotel.cancelReservation(name);
                }
                case 4 -> hotel.viewReservations();
                case 5 -> {
                    System.out.println("👋 Thank you for using Hotel Reservation System!");
                    return;
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }
}
