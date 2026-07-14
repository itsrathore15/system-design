package model;
import enums.*;

public class ParkingGate {
    private String gateId;
    private GateType gateType;

    public ParkingGate(String gateId,GateType gateType){
        this.gateId = gateId;
        this.gateType = gateType;
        System.out.println("Gate " + this.gateId + " Type - "+ this.gateType + "created");
    }

}
