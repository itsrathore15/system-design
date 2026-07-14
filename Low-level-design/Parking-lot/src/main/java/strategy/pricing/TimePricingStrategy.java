package strategy.pricing;
import java.util.Map;

import enums.*;

public class TimePricingStrategy implements PricingStrategy{
    private TimeSlots timeSlot;
  
    public TimePricingStrategy(TimeSlots timeSlot){
        this.timeSlot = timeSlot;
    }
    
    @Override
    public double calculateFee(double hours){
        return hours*timeSlot.getRate();
    }
    
}
