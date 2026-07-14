

import model.*;
import service.*;
import simulation.CustomerTask;
import strategy.payment.CardPaymentStrategy;
import strategy.payment.UpiPaymentStrategy;
import strategy.pricing.HourlyPricingStrategy;
import strategy.pricing.PricingStrategy;
import strategy.pricing.TimePricingStrategy;

import java.util.HashMap;
import java.util.Map;

import enums.*;

public class Main {
    public static void main(String[] args){
        System.out.println("Initialising Parking Lot System");

        ParkingLot parkingLot = new ParkingLot(2,5,2,2);

        // PricingStrategy pricingStrategy = new HourlyPricingStrategy();
        PricingStrategy pricingStrategy = new TimePricingStrategy(TimeSlots.EVENING);

        ParkingLotService parkingLotService = new ParkingLotService(parkingLot,pricingStrategy);
        


        // Customer customer = new Customer("C1","Sunil",VehicleType.CAR, "RJ10");

        // Ticket issuedTicket = parkingLotService.parkVehicle(customer);

        // try {
        //     Thread.sleep(60000); // 2000 milliseconds = 2 seconds
        // } catch (InterruptedException e) {
        //     e.printStackTrace();
        // }

        // CardPaymentStrategy paymentStrategy = new CardPaymentStrategy();

        // parkingLotService.setPaymentStrategy(paymentStrategy);

        // boolean result = parkingLotService.unparkVehicle(issuedTicket);

        // if(result){
        //     System.out.println("Payment Sucessful, Vehicle Unparked");
        // }


        //  Simulating Concurrent users
        Customer c1 = new Customer("C1", "Sunil", VehicleType.CAR, "RJ10");
        Customer c2 = new Customer("C2", "Rahul", VehicleType.CAR, "RJ11");
        Customer c3 = new Customer("C3", "Amit", VehicleType.BIKE, "RJ12");
        Customer c4 = new Customer("C4", "Rohan", VehicleType.CAR, "RJ13");

        Thread t1 = new Thread(new CustomerTask(c1, parkingLotService, new CardPaymentStrategy()));
        Thread t2 = new Thread(new CustomerTask(c2, parkingLotService, new UpiPaymentStrategy()));
        Thread t3 = new Thread(new CustomerTask(c3, parkingLotService, new CardPaymentStrategy()));
        Thread t4 = new Thread(new CustomerTask(c4, parkingLotService, new UpiPaymentStrategy()));

        t1.start();
        t2.start();
        t3.start();
        t4.start();
    }

}
