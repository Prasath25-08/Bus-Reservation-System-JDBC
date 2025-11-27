package busResv;

import java.sql.SQLException;
import java.util.Scanner;

public class BusDemo {

    public static void main(String[] args) throws SQLException {

        BusDAO busdao = new BusDAO();
        busdao.displayBusInfo();

        Scanner scanner = new Scanner(System.in);
        int userOpt = 1;

        while (userOpt == 1) {

            System.out.println("Enter 1 to Book Ticket");
            System.out.println("Enter 2 to Exit");
            System.out.print("Your choice: ");
            userOpt = scanner.nextInt();

            if (userOpt == 1) {

                Booking booking = new Booking();

                if (booking.isAvailable()) {
                    BookingDAO bookingdao = new BookingDAO();
                    bookingdao.addBooking(booking);
                    System.out.println("✅ Your booking is confirmed");
                } else {
                    System.out.println("❌ Sorry. Bus is full. Try another bus or date.");
                }

            } else if (userOpt == 2) {
                System.out.println("Thank you for using Bus Reservation System");
            } else {
                System.out.println("Invalid option. Please try again.");
                userOpt = 1; // keep looping
            }
        }

        scanner.close();
    }
}
