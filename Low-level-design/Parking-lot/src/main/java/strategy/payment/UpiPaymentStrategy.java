package strategy.payment;

public class UpiPaymentStrategy implements PaymentStrategy{
    @Override
    public boolean pay(double amountToPay){
        System.out.println("Payment with UPI is sucessful");
        return true;
    }
}
