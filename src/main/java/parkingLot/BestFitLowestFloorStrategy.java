package parkingLot;

import java.util.List;

public class BestFitLowestFloorStrategy implements SpotAssignmentStrategy{

    @Override
    public SpotRef suggestSpot(Vehicle v, ParkingLot lot, String gateId) {
        List<ParkingSpotType> spotPrefs = lot.fetchSupportedSpotTypes(v.getVehicleType());
        for (ParkingSpotType spotType : spotPrefs){
            for (ParkingFloor floor: lot.getParkingFloors()){
                ParkingSpot parkingSpot = floor.peekFirstSpot(spotType);
                if (parkingSpot!=null)
                    return new SpotRef(parkingSpot.getId(), v, floor.getFloorNo(), parkingSpot.getSpotType());
            }
        }

        return null;
    }
}
