package model;

import java.time.Instant;
// import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;


public class Ticket {
    private Customer customer;
    private String ticketId;
    private ZonedDateTime entryTime;
    private ZonedDateTime exitTime;
    private int totalAmount;
    private ParkingSpot parkingSpot;
    private double amountToPay;


    public Ticket(String ticketId, Customer customer,ParkingSpot parkingSpot){
        this.ticketId = ticketId;
        this.entryTime = ZonedDateTime.now(ZoneId.of("Asia/Kolkata"));
        this.exitTime = null;
        this.totalAmount = 0;
        this.customer = customer;
        this.parkingSpot = parkingSpot;
        this.amountToPay = 0;
        System.out.println("Ticket " + ticketId + " created at "+entryTime + " for Customer "+ customer.getCustomerId());
    }

    public String getTicketId(){
        return this.ticketId;
    }
    public ZonedDateTime getEntryTime(){
        return this.entryTime;
    }
    public ZonedDateTime getExitTime(){
        return this.exitTime;
    }
    public int getTotalAmount(){
        return this.totalAmount;
    }
    public Customer getCustomer(){
        return this.customer;
    }
    public ParkingSpot getParkingSpot(){
        return this.parkingSpot;
    }

    public void setExitTime(ZonedDateTime exitTime){
        this.exitTime = exitTime;
    }

    public void setAmount(double amountToPay){
        this.amountToPay = amountToPay;
    }

}
