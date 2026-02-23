package javaapplication12.Model;
public class Flight {
    private String flightId, airline, origin, destination, departureTime, arrivalTime, aircraftModel, status;
    private int seats;

    public Flight(String flightId, String airline, String origin, String destination,
                  String departureTime, String arrivalTime, String aircraftModel,
                  int seats, String status) {
        this.flightId = flightId;
        this.airline = airline;
        this.origin = origin;
        this.destination = destination;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.aircraftModel = aircraftModel;
        this.seats = seats;
        this.status = status;
    }

    // Getters
    public String getFlightId() { return flightId; }
    public String getAirline() { return airline; }
    public String getOrigin() { return origin; }
    public String getDestination() { return destination; }
    public String getDepartureTime() { return departureTime; }
    public String getArrivalTime() { return arrivalTime; }
    public String getAircraftModel() { return aircraftModel; }
    public int getSeats() { return seats; }
    public String getStatus() { return status; }
}

