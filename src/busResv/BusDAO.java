package busResv;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class BusDAO {

    // Display all bus details
    public void displayBusInfo() throws SQLException {

        String query = "SELECT id, ac, capacity FROM bus";
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(query);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            int id = rs.getInt("id");
            int ac = rs.getInt("ac");
            int capacity = rs.getInt("capacity");

            System.out.println("Bus No: " + id);

            if (ac == 1)
                System.out.println("AC: Yes");
            else
                System.out.println("AC: No");

            System.out.println("Capacity: " + capacity);
            System.out.println("---------------------------------------");
        }

        rs.close();
        ps.close();
        con.close();
    }

    // Get capacity of a bus by bus id
    public int getCapacity(int busId) throws SQLException {

        String query = "SELECT capacity FROM bus WHERE id = ?";
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(query);
        ps.setInt(1, busId);
        ResultSet rs = ps.executeQuery();

        int capacity = 0;

        if (rs.next()) {
            capacity = rs.getInt("capacity");
        }

        rs.close();
        ps.close();
        con.close();

        return capacity;
    }
}
