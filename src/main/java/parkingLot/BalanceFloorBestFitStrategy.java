package parkingLot;

import java.util.List;

public class BalanceFloorBestFitStrategy implements SpotAssignmentStrategy{
    @Override
    public SpotRef suggestSpot(Vehicle v, ParkingLot lot, String gateId) {
        List<ParkingSpotType> parkingSpotTypes = lot.fetchSupportedSpotTypes(v.getVehicleType());
        for (ParkingSpotType type : parkingSpotTypes){
            int maxvalue = Integer.MIN_VALUE;
            ParkingFloor floorWithMaxFreeSpots = null;
            for (ParkingFloor floor : lot.fetchFloors()){
                int size = floor.fetchFreeSpotListBySpotType(type).size();
                if (size>maxvalue){
                    maxvalue = size;
                    floorWithMaxFreeSpots = floor;
                }
            }

            if (floorWithMaxFreeSpots !=null){
                ParkingSpot parkingSpot = floorWithMaxFreeSpots.peekFirstSpot(type);
                if (parkingSpot!=null){
                    return new SpotRef(parkingSpot.getId(), v, floorWithMaxFreeSpots.getFloorNo(), parkingSpot.getSpotType());
                }
            }
        }
        return null;
    }
}
