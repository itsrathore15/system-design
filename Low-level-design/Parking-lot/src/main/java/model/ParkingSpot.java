package model;

import java.util.concurrent.locks.ReentrantLock;

public class ParkingSpot {
    private String spotId;
    private boolean status;
    private final ReentrantLock lock = new ReentrantLock();

    public ParkingSpot(String spot_id){
        // System.out.println("Parking Spot " + spot_id +  " Created");
        this.spotId = spot_id;
        this.status = true;
    }

    public String getSpotId(){
        return this.spotId;
    }

    public boolean getStatus(){
        return this.status;
    }

    // public void changeStatus(boolean status){
    //     this.status = status;
    // }

    public boolean occupy(){
        lock.lock();
        try{
            if(this.status){
                this.status = false;
                return true;
            }
            return false;
        }
        finally{
            lock.unlock();
        }
    }

    public void release(String customerId){
        lock.lock();
        try{
            this.status = true;
            System.out.println("Relased Spot " + this.spotId + " occupied by "+ customerId);
        }
        finally{
            lock.unlock();
        }
    }
}
