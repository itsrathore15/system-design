package strategy.pricing;

public class HourlyPricingStrategy implements PricingStrategy{
    
    @Override
    public double calculateFee(double hours){
        return hours*50.0;
    }
    
}
