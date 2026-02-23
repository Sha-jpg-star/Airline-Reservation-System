package javaapplication12.DAO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Vector;
import javax.swing.table.DefaultTableModel;
import javaapplication12.Model.Booking;
import javax.swing.JComboBox;

public class BookingDAO {

    private Connection con;

    public BookingDAO() {
        try {
            con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/airline_db",
                "root",
                ""
            );
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public void loadFlightIds(JComboBox<String> cmb) {
        try {
            cmb.removeAllItems();
            cmb.addItem("-- Select Flight ID --");

            String sql = "SELECT flightId FROM flight";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                cmb.addItem(rs.getString("flightId"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    //insert
    public void addBooking(Booking b) {
        try {
            String sql = "INSERT INTO booking VALUES (?,?,?,?,?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, b.getBookingId());
            ps.setString(2, b.getFlightId());
            ps.setString(3, b.getAirline());
            ps.setString(4, b.getOrigin());
            ps.setString(5, b.getDestination());
            ps.setString(6, b.getPassengerName());
            ps.setString(7, b.getPassengerEmail());
            ps.setString(8, b.getPassengerPhone());

            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // update
    public void updateBooking(Booking b) {
        try {
            String sql = "UPDATE booking SET flightId=?, airline=?, origin=?, destination=?, passengerName=?, passengerEmail=?, passengerPhone=? WHERE bookingId=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, b.getFlightId());
            ps.setString(2, b.getAirline());
            ps.setString(3, b.getOrigin());
            ps.setString(4, b.getDestination());
            ps.setString(5, b.getPassengerName());
            ps.setString(6, b.getPassengerEmail());
            ps.setString(7, b.getPassengerPhone());
            ps.setString(8, b.getBookingId());

            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // delete
    public void deleteBooking(String bookingId) {
        try {
            String sql = "DELETE FROM booking WHERE bookingId=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, bookingId);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    
 public List<Booking> getAllBookings() {

    List<Booking> list = new ArrayList<>();

    try {
        String sql = "SELECT * FROM booking";
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(sql);

        while (rs.next()) {
            Booking b = new Booking(
                rs.getString("bookingId"),
                rs.getString("flightId"),
                rs.getString("airline"),
                rs.getString("origin"),
                rs.getString("destination"),
                rs.getString("passengerName"),
                rs.getString("passengerEmail"),
                rs.getString("passengerPhone")
            );
            list.add(b);
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return list;
}

    public void loadBookings(DefaultTableModel model) {
         try {
        model.setRowCount(0); // clear exiting row

        String sql = "SELECT * FROM booking";
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(sql);

        while (rs.next()) {
            model.addRow(new Object[]{
                rs.getString("bookingId"),
                rs.getString("flightId"),
                rs.getString("airline"),
                rs.getString("origin"),
                rs.getString("destination"),
                rs.getString("passengerName"),
                rs.getString("passengerEmail"),
                rs.getString("passengerPhone")
            });
        }

    } catch (Exception e) {
        e.printStackTrace();
    }
    }

    public void bookingTable(DefaultTableModel model) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

}
