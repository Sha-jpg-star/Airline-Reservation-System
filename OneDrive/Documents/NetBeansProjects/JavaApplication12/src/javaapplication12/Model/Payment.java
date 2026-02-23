package javaapplication12.Model;

import java.util.Date;

public class Payment {

    private String paymentId;
    private String flightId;
    private String bookingId;
    private String passengerId;
    private Date paymentDate;          
    private String passengerName;
    private String paymentMethod;
    private double amount;

    
    public Payment(String paymentId, String flightId, String bookingId,
                   String passengerId, Date paymentDate,
                   String passengerName, String paymentMethod,
                   double amount) {

        this.paymentId = paymentId;
        this.flightId = flightId;
        this.bookingId = bookingId;
        this.passengerId = passengerId;
        this.paymentDate = paymentDate;
        this.passengerName = passengerName;
        this.paymentMethod = paymentMethod;
        this.amount = amount;
    }

    
    public Payment() {}

  
    public String getPaymentId() { return paymentId; }
    public void setPaymentId(String paymentId) { this.paymentId = paymentId; }

    public String getFlightId() { return flightId; }
    public void setFlightId(String flightId) { this.flightId = flightId; }

    public String getBookingId() { return bookingId; }
    public void setBookingId(String bookingId) { this.bookingId = bookingId; }

    public String getPassengerId() { return passengerId; }
    public void setPassengerId(String passengerId) { this.passengerId = passengerId; }

    public Date getPaymentDate() { return paymentDate; }
    public void setPaymentDate(Date paymentDate) { this.paymentDate = paymentDate; }

    public String getPassengerName() { return passengerName; }
    public void setPassengerName(String passengerName) { this.passengerName = passengerName; }

    public String getPaymentMethod() { return paymentMethod; }
    public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }
}
