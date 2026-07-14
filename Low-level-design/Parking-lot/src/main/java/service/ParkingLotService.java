package service;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.Map;

import enums.VehicleType;

import java.time.Duration;

// import model.ParkingFloor;
// import model.ParkingLot;
// import model.ParkingSpot;
import model.*;
import strategy.payment.PaymentStrategy;
// import strategy.*;
import strategy.pricing.PricingStrategy;

public class ParkingLotService {
    private ParkingLot parkingLot;
    private PricingStrategy pricingStrategy;
    // private PaymentStrategy paymentStrategy;

    public ParkingLotService(ParkingLot parkingLot,PricingStrategy pricingStrategy){
        this.parkingLot = parkingLot;
        this.pricingStrategy = pricingStrategy;
    }

    public ParkingSpot getAvailableSpot(String customer_id){
        Map<String,ParkingFloor> floors = this.parkingLot.getFloors();

        for(Map.Entry<String,ParkingFloor> entry : floors.entrySet()){
            String floor_id = entry.getKey();
            ParkingFloor floor = entry.getValue();

            Map<String, ParkingSpot> spots  = floor.getSpots();

            for(Map.Entry<String,ParkingSpot> e : spots.entrySet()){
                String spot_id = e.getKey();
                ParkingSpot spot = e.getValue();
                boolean spotStatus = spot.occupy();
                if(spotStatus == true){
                    System.out.println("Spot " + spot_id + " is Available at Floor "+floor_id + " for Customer "+ customer_id);
                    return spot;
                }
            }
        }
        System.out.println("No available spots at this moment");
        return null;
    }


    // synchronized class here can avoid race condition
    public Ticket parkVehicle(Customer customer){
        // return ;
        // VehicleType vehicleType = customer.
        ParkingSpot availableSpot =  this.getAvailableSpot(customer.getCustomerId());
        // availableSpot.changeStatus(false);

        Ticket issuedTicket = new Ticket("T1",customer,availableSpot);

        return issuedTicket;
    }

    public boolean unparkVehicle(Ticket ticket,PaymentStrategy paymentStrategy){
        ZonedDateTime exitTime = ZonedDateTime.now(ZoneId.of("Asia/Kolkata"));
        // System.out.println("Exit time - "+ exitTime);
        ticket.setExitTime(exitTime);

        ZonedDateTime entryTime = ticket.getEntryTime();
        Duration timeElapsed = Duration.between(entryTime, exitTime);
        Double hours = timeElapsed.toMinutes()/60.0;

        System.out.println("Hours elapsed - " + hours);

        Double amountToPay = this.pricingStrategy.calculateFee(hours);
        
        ticket.setAmount(amountToPay);
    
        System.out.println("Amount to be Paid by Customer " + ticket.getCustomer().getCustomerId() + " - " + amountToPay);

        boolean paymentResult = paymentStrategy.pay(amountToPay);

        ParkingSpot spot = ticket.getParkingSpot();

        spot.release(ticket.getCustomer().getCustomerId());

        return paymentResult;
    }
}
