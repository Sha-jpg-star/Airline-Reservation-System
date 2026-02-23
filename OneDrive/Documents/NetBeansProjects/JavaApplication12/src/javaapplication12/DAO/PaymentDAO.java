package javaapplication12.DAO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import javaapplication12.Model.Payment;
import javaapplication12.View.DBConnection;

public class PaymentDAO {

    Connection conn;

    public PaymentDAO() {
        conn = DBConnection.getConnection();
    }

   public boolean addPayment(Payment p) {
    String sql = "INSERT INTO payment (paymentId, flightId, bookingId, passengerId, paymentDate, passengerName, paymentMethod, amount) VALUES (?,?,?,?,?,?,?,?)";
    try {
        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setString(1, p.getPaymentId());
        ps.setString(2, p.getFlightId());
        ps.setString(3, p.getBookingId());
        ps.setString(4, p.getPassengerId());

       
        java.sql.Date sqlDate = new java.sql.Date(p.getPaymentDate().getTime());
        ps.setDate(5, sqlDate);

        ps.setString(6, p.getPassengerName());
        ps.setString(7, p.getPaymentMethod());
        ps.setDouble(8, p.getAmount());

        return ps.executeUpdate() > 0;

    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
}


    public boolean updatePayment(Payment p) {
    String sql = "UPDATE payment SET flightId=?, bookingId=?, passengerId=?, paymentDate=?, passengerName=?, paymentMethod=?, amount=? WHERE paymentId=?";
    try {
        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setString(1, p.getFlightId());
        ps.setString(2, p.getBookingId());
        ps.setString(3, p.getPassengerId());

        
        java.sql.Date sqlDate = new java.sql.Date(p.getPaymentDate().getTime());
        ps.setDate(4, sqlDate);

        ps.setString(5, p.getPassengerName());
        ps.setString(6, p.getPaymentMethod());
        ps.setDouble(7, p.getAmount());
        ps.setString(8, p.getPaymentId());

        return ps.executeUpdate() > 0;

    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
}


    // Delete payment
    public boolean deletePayment(String paymentId) {
        String sql = "DELETE FROM payment WHERE paymentId=?";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, paymentId);
            int i = ps.executeUpdate();
            return i > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

   
    public List<Payment> getAllPayments() {
        List<Payment> list = new ArrayList<>();
        String sql = "SELECT * FROM payment";
        try {
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                Payment p = new Payment(
                    rs.getString("paymentId"),
                rs.getString("flightId"),
                rs.getString("bookingId"),
                rs.getString("passengerId"),
                rs.getDate("paymentDate"),          
                rs.getString("passengerName"),
                rs.getString("paymentMethod"),      
                rs.getDouble("amount")
                );
                list.add(p);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}
