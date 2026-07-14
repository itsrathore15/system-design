

package model;

// import ParkingSpot;

import java.util.HashMap;
import java.util.Map;


public class ParkingFloor {
    private String floorId;
    // private Map<String, ParkingSpot> spotsMap = new HashMap<>();
    private Map<String, ParkingSpot> spotsMap = new HashMap<>();

    public ParkingFloor(String floor_id){
        System.out.println("Parking Floor " + floor_id + " Created");
        this.floorId = floor_id;
    }

    public Map<String, ParkingSpot> getSpots(){
        return this.spotsMap;
    }

    public void addSpot(String spot_id){
        ParkingSpot spot = new ParkingSpot(spot_id);
        this.spotsMap.put(spot_id,spot);
        System.out.println("Parking Spot " + spot_id + " created");
    }

    public void removeSpot(String spot_id){
        this.spotsMap.remove(spot_id);
    }

    // public 
    
}


