package javaapplication12.DAO;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import javaapplication12.Model.Flight;

public class FlightDAO {
    private Connection conn;

    public FlightDAO(Connection conn) {
        this.conn = conn;
    }

    // add
    public boolean addFlight(Flight f) {
        String sql = "INSERT INTO flights(flight_id, airline, origin, destination, departure_time, arrival_time, aircraft_model, seats, status) VALUES(?,?,?,?,?,?,?,?,?)";
        try (PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, f.getFlightId());
            pst.setString(2, f.getAirline());
            pst.setString(3, f.getOrigin());
            pst.setString(4, f.getDestination());
            pst.setString(5, f.getDepartureTime());
            pst.setString(6, f.getArrivalTime());
            pst.setString(7, f.getAircraftModel());
            pst.setInt(8, f.getSeats());
            pst.setString(9, f.getStatus());
            return pst.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // update
    public boolean updateFlight(Flight f) {
        String sql = "UPDATE flights SET airline=?, origin=?, destination=?, departure_time=?, arrival_time=?, aircraft_model=?, seats=?, status=? WHERE flight_id=?";
        try (PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, f.getAirline());
            pst.setString(2, f.getOrigin());
            pst.setString(3, f.getDestination());
            pst.setString(4, f.getDepartureTime());
            pst.setString(5, f.getArrivalTime());
            pst.setString(6, f.getAircraftModel());
            pst.setInt(7, f.getSeats());
            pst.setString(8, f.getStatus());
            pst.setString(9, f.getFlightId());
            return pst.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // delete
    public boolean deleteFlight(String flightId) {
        String sql = "DELETE FROM flights WHERE flight_id=?";
        try (PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, flightId);
            return pst.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // get all flights
    public List<Flight> getAllFlights() {
        List<Flight> list = new ArrayList<>();
        String sql = "SELECT * FROM flights";
        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Flight f = new Flight(
                        rs.getString("flight_id"),
                        rs.getString("airline"),
                        rs.getString("origin"),
                        rs.getString("destination"),
                        rs.getString("departure_time"),
                        rs.getString("arrival_time"),
                        rs.getString("aircraft_model"),
                        rs.getInt("seats"),
                        rs.getString("status")
                );
                list.add(f);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}



    
