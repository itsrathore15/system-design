package model;

import enums.VehicleType;

public class Customer {

    private String customerId;
    private String name;
    private Vehicle vehicle;

    public Customer(String customer_id, String name, VehicleType vehicleType, String vehicleNumber){
        this.customerId = customer_id;
        this.name = name;
        this.vehicle = new Vehicle(vehicleNumber,vehicleType);;
    }

    public String getCustomerId(){
        return this.customerId;
    }

    public String getCustomerName(){
        return this.name;
    }

    public Vehicle getCustomerVehicle(){
        return this.vehicle;
    }

}