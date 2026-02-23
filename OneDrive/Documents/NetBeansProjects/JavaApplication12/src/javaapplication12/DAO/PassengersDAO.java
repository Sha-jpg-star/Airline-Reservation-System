package javaapplication12.DAO;

import javaapplication12.Model.Passengers;
import javaapplication12.View.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class PassengersDAO {

    // get all
    public List<Passengers> getAllPassengers() {
        List<Passengers> list = new ArrayList<>();
        try {
            Connection con = DBConnection.getConnection();
            String sql = "SELECT * FROM passengers";
            PreparedStatement pst = con.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                Passengers p = new Passengers(
                    rs.getString("pid"),
                    rs.getString("passport_no"),
                    rs.getString("name"),
                    rs.getString("email"),
                    rs.getString("phone")
                );
                list.add(p);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // add
    public boolean addPassenger(Passengers p) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "INSERT INTO passengers(pid,passport_no,name,email,phone) VALUES (?,?,?,?,?)";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, p.getPid());
            pst.setString(2, p.getPassportNo());
            pst.setString(3, p.getName());
            pst.setString(4, p.getEmail());
            pst.setString(5, p.getPhone());
            return pst.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // update
    public boolean updatePassenger(Passengers p) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "UPDATE passengers SET passport_no=?, name=?, email=?, phone=? WHERE pid=?";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, p.getPassportNo());
            pst.setString(2, p.getName());
            pst.setString(3, p.getEmail());
            pst.setString(4, p.getPhone());
            pst.setString(5, p.getPid());
            return pst.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // delete
    public boolean deletePassenger(String pid) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "DELETE FROM passengers WHERE pid=?";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, pid);
            return pst.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}





