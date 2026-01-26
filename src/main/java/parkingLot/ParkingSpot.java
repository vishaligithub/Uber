package parkingLot;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

@Data
@AllArgsConstructor
@ToString
public class ParkingSpot {

    private String id;
    private ParkingSpotType spotType;
    private boolean occupied;
    private int floorNo;
    private Map<String, Integer> gateToDistanceMap = new HashMap<>();

    public int distanceFromGate(String gate){
        return gateToDistanceMap.getOrDefault(gate, Integer.MAX_VALUE/4);
    }

    public boolean canFit(VehicleType vehicleType){
        switch (vehicleType){
            case BIKE: return this.spotType == ParkingSpotType.SMALL || spotType == ParkingSpotType.MEDIUM || spotType == ParkingSpotType.LARGE;
            case CAR: return spotType == ParkingSpotType.MEDIUM || spotType == ParkingSpotType.LARGE;
            case TRUCK: return  spotType == ParkingSpotType.LARGE;
            case EV : return this.spotType == ParkingSpotType.EV || spotType == ParkingSpotType.MEDIUM || spotType == ParkingSpotType.LARGE;
        }
        return false;
    }
}
