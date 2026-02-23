import java.util.Scanner;

public class HotelBookingSystem {

    static final int TOTAL_ROOMS = 10;
    static boolean[] isBooked = new boolean[TOTAL_ROOMS];
    static String[] customerName = new String[TOTAL_ROOMS];

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== HOTEL ROOM BOOKING SYSTEM =====");
            System.out.println("1. View Available Rooms");
            System.out.println("2. Book a Room");
            System.out.println("3. Cancel Booking");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            while (!sc.hasNextInt()) {
                System.out.println("Invalid input! Please enter a number.");
                sc.next();
            }

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    viewAvailableRooms();
                    break;

                case 2:
                    bookRoom(sc);
                    break;

                case 3:
                    cancelBooking(sc);
                    break;

                case 4:
                    System.out.println("Thank you for using the system!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 4);

        sc.close();
    }

    // View Available Rooms
    public static void viewAvailableRooms() {
        System.out.println("\nAvailable Rooms:");
        boolean found = false;

        for (int i = 0; i < TOTAL_ROOMS; i++) {
            if (!isBooked[i]) {
                System.out.println("Room " + (i + 1));
                found = true;
            }
        }

        if (!found) {
            System.out.println("No rooms available.");
        }
    }

    // Book Room
    public static void bookRoom(Scanner sc) {
        System.out.print("Enter room number to book (1-" + TOTAL_ROOMS + "): ");

        if (!sc.hasNextInt()) {
            System.out.println("Invalid input! Booking failed.");
            sc.next();
            return;
        }

        int roomNumber = sc.nextInt();

        if (roomNumber < 1 || roomNumber > TOTAL_ROOMS) {
            System.out.println("Invalid room number!");
            return;
        }

        if (isBooked[roomNumber - 1]) {
            System.out.println("Room already booked!");
            return;
        }

        sc.nextLine(); // clear buffer
        System.out.print("Enter customer name: ");
        String name = sc.nextLine();

        isBooked[roomNumber - 1] = true;
        customerName[roomNumber - 1] = name;

        System.out.println("Room " + roomNumber + " successfully booked for " + name);
    }

    // Cancel Booking
    public static void cancelBooking(Scanner sc) {
        System.out.print("Enter room number to cancel booking (1-" + TOTAL_ROOMS + "): ");

        if (!sc.hasNextInt()) {
            System.out.println("Invalid input! Cancellation failed.");
            sc.next();
            return;
        }

        int roomNumber = sc.nextInt();

        if (roomNumber < 1 || roomNumber > TOTAL_ROOMS) {
            System.out.println("Invalid room number!");
            return;
        }

        if (!isBooked[roomNumber - 1]) {
            System.out.println("Room is not currently booked!");
            return;
        }

        isBooked[roomNumber - 1] = false;
        customerName[roomNumber - 1] = null;

        System.out.println("Booking for Room " + roomNumber + " has been cancelled.");
    }
}