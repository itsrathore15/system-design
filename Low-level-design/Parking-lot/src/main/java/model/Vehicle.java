
package model;
import enums.*;

public class Vehicle{
    private String vehicleNumber;
    private VehicleType vehicle_type;

    public Vehicle(String vehicleNumber, VehicleType vehicle_type){
        this.vehicleNumber = vehicleNumber;
        this.vehicle_type = vehicle_type;
        System.out.println("New Vehicle registered - "+ this.vehicle_type + " "+this.vehicleNumber+" ");
    }

}