package parkingLot;

import java.util.List;
import java.util.NavigableSet;

public class NearestGateSpotAssignmentStrategy implements SpotAssignmentStrategy{
    int k = 0;
    public NearestGateSpotAssignmentStrategy(int k ){
        this.k = k;
    }
    @Override
    public SpotRef suggestSpot(Vehicle v, ParkingLot lot, String gateId) {
        List<ParkingSpotType> parkingSpotTypes = lot.fetchSupportedSpotTypes(v.getVehicleType());
        for (ParkingSpotType spotType : parkingSpotTypes){
            int bestDist = Integer.MAX_VALUE;
            ParkingSpot bestSpot = null;
            List<ParkingFloor> parkingFloors = lot.fetchFloors();
            for (ParkingFloor floor : parkingFloors){
                NavigableSet<ParkingSpot> parkingSpots = floor.fetchFreeSpotListBySpotType(spotType);
                int seen = 0;
                for (ParkingSpot spot : parkingSpots){
                    if (seen++>k) break;
                    int distanceFromGate = spot.distanceFromGate(gateId);
                    if (bestDist>distanceFromGate){
                        bestDist = distanceFromGate;
                        bestSpot = spot;
                    }
                }
                if (bestSpot!=null)
                    return new SpotRef(bestSpot.getId(), v, floor.getFloorNo(), bestSpot.getSpotType());
            }

        }
        return null;
    }
}
