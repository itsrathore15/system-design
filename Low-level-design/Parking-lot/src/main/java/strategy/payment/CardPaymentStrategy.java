package strategy.payment;

public class CardPaymentStrategy implements PaymentStrategy{

    @Override
    public boolean pay(double amountToPay){
        System.out.println("Payment with card is successful");
        return true;
    }
    
}
