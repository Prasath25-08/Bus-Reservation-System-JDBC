package busResv;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Date;

public class BookingDAO {

    // Get number of seats already booked for a bus on a date
    public int getBookedCount(int busNo, Date travelDate) throws SQLException {

        String query = "SELECT COUNT(*) FROM booking WHERE bus_no = ? AND travel_date = ?";
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(query);

        java.sql.Date sqlDate = new java.sql.Date(travelDate.getTime());
        ps.setInt(1, busNo);
        ps.setDate(2, sqlDate);

        ResultSet rs = ps.executeQuery();
        rs.next();
        int count = rs.getInt(1);

        rs.close();
        ps.close();
        con.close();

        return count;
    }

    // Insert a new booking
    public void addBooking(Booking booking) throws SQLException {

        String query = "INSERT INTO booking (passenger_name, bus_no, travel_date) VALUES (?, ?, ?)";
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(query);

        java.sql.Date sqlDate = new java.sql.Date(booking.getTravelDate().getTime());

        ps.setString(1, booking.getPassengerName());
        ps.setInt(2, booking.getBusNo());
        ps.setDate(3, sqlDate);

        ps.executeUpdate();

        ps.close();
        con.close();
    }
}
