package simulation;

import model.Customer;
import model.Ticket;
import service.ParkingLotService;
import strategy.payment.PaymentStrategy;

public class CustomerTask implements Runnable{
    private final Customer customer;
    private final ParkingLotService parkingLotService;
    private final PaymentStrategy paymentStrategy;

    public CustomerTask(Customer customer,ParkingLotService parkingLotService,PaymentStrategy paymentStrategy) {
        this.customer = customer;
        this.parkingLotService = parkingLotService;
        this.paymentStrategy = paymentStrategy;
    }

    @Override
    public void run(){
        System.out.println(Thread.currentThread().getName() + " arrived: " + this.customer.getCustomerName());

        Ticket ticket = parkingLotService.parkVehicle(customer);

        try {
            Thread.sleep(60000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        // this.parkingLotService.setPaymentStrategy(this.paymentStrategy);
        parkingLotService.unparkVehicle(ticket,this.paymentStrategy);
    }
    
}
