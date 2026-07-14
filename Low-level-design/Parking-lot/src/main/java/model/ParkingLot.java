
package model;

import java.util.HashMap;
import java.util.Map;

import enums.GateType;

// import ParkingFloor;


public class ParkingLot{
    private Map<String,ParkingFloor> floors_map = new HashMap<>();
    private Map<String,ParkingGate> gatesMap = new HashMap<>();

    public ParkingLot(int floorCount, int spotCount, int entryGateCount, int exitGateCount){
        for(int i=0;i<floorCount;i++){
            String floorId = "F"+i;
            ParkingFloor floor = new ParkingFloor(floorId);
            for(int j=0;j<spotCount;j++){
                String spotId = floorId+"S"+j;
                floor.addSpot(spotId);
            }
            floors_map.put(floorId, floor);
        }
        for(int i=0;i<exitGateCount;i++){
            String gateId = "G"+i;
            ParkingGate gate = new ParkingGate(gateId, GateType.ENTRY);
            gatesMap.put(gateId, gate);
        }
        for(int i=0;i<entryGateCount;i++){
            String gateId = "EG"+i;
            ParkingGate gate = new ParkingGate(gateId, GateType.EXIT);
            gatesMap.put(gateId, gate);
        }
        System.out.println("Parking Lot system Created");
    }

    public Map<String,ParkingFloor> getFloors(){
        return this.floors_map;
    }

    public void addFloor(String floor_id, int spotCount){
        ParkingFloor floor = new ParkingFloor(floor_id);
        this.floors_map.put(floor_id,floor);
    }

    public void removeFloor(String floor_id){
        this.floors_map.remove(floor_id);
    }
    
}