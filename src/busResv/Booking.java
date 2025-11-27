package busResv;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;
import java.sql.SQLException;

public class Booking {

    private String passengerName;
    private int busNo;
    private Date travelDate;

    public Booking() {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter name of passenger: ");
        passengerName = scanner.next();

        System.out.print("Enter bus no: ");
        busNo = scanner.nextInt();

        // Input date in MySQL compatible format
        System.out.print("Enter travel date (yyyy-MM-dd): ");
        String dateInput = scanner.next();

        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        dateFormat.setLenient(false);

        try {
            travelDate = dateFormat.parse(dateInput);
        } catch (ParseException e) {
            System.out.println("❌ Invalid date format. Please restart booking.");
            travelDate = null;
        }
    }

    // Getters (needed for BookingDAO)
    public String getPassengerName() {
        return passengerName;
    }

    public int getBusNo() {
        return busNo;
    }

    public Date getTravelDate() {
        return travelDate;
    }

    // Check seat availability
    public boolean isAvailable() throws SQLException {

        if (travelDate == null) {
            return false;
        }

        BusDAO busdao = new BusDAO();
        BookingDAO bookingdao = new BookingDAO();

        int capacity = busdao.getCapacity(busNo);
        int booked = bookingdao.getBookedCount(busNo, travelDate);

        // 🔍 DEBUG LINES – add these:
        System.out.println("DEBUG → Bus No: " + busNo);
        System.out.println("DEBUG → Capacity in DB: " + capacity);
        System.out.println("DEBUG → Already booked for that date: " + booked);

        return booked < capacity;
    }

}
