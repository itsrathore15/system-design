package enums;

public enum TimeSlots {
    MORNING(50.0),
    AFTERNOON(70.0),
    EVENING(100.0);

    private final double rate;

    private TimeSlots(double rate){
        this.rate = rate;
    }
    public double getRate(){
        return this.rate;
    }
}
