package parkingLot;

import lombok.Data;

import java.util.*;
import java.util.concurrent.locks.ReentrantLock;

@Data
public class ParkingFloor {

    private int floorNo;
    private NavigableSet<ParkingSpot> freeSmall;
    private NavigableSet<ParkingSpot> freeMedium;
    private NavigableSet<ParkingSpot> freeLarge;
    private NavigableSet<ParkingSpot> freeEV;
    private Map<String, ParkingSpot> spotMap = new HashMap<>();
    private ReentrantLock lock = new ReentrantLock();


    public ParkingFloor(int floorNo, Comparator<ParkingSpot> ordering){
        this.floorNo = floorNo;
        this.freeSmall = new TreeSet<>(ordering);
        this.freeMedium = new TreeSet<>(ordering);
        this.freeLarge = new TreeSet<>(ordering);
        this.freeEV = new TreeSet<>(ordering);
    }

    public void addSpot(ParkingSpot parkingSpot){
        if (parkingSpot.getFloorNo() != this.floorNo){
            throw new RuntimeException("incorrect floor no");
        }
        NavigableSet<ParkingSpot> parkingSpots = fetchFreeSpotListBySpotType(parkingSpot.getSpotType());
        if (parkingSpots!=null){
            spotMap.put(parkingSpot.getId(), parkingSpot);
            parkingSpots.add(parkingSpot);
        }
    }

    public ParkingSpot peekFirstSpot(ParkingSpotType spotType){
        NavigableSet<ParkingSpot> parkingSpots = fetchFreeSpotListBySpotType(spotType);
        if (parkingSpots!=null){
            return parkingSpots.first();
        }
        return null;
    }

    public NavigableSet<ParkingSpot> fetchFreeSpotListBySpotType(ParkingSpotType parkingSpotType){
        switch (parkingSpotType){
            case MEDIUM: return freeMedium;
            case SMALL: return freeSmall;
            case LARGE: return freeLarge;
            case EV: return freeEV;
        }
        return null;
    }

    public boolean tryReserving(String spotId, Vehicle vehicle){
        if (!spotMap.containsKey(spotId))
            throw new RuntimeException("spot is invalid");
        ParkingSpot spot = spotMap.get(spotId);
        if (!spot.canFit(vehicle.getVehicleType()))
            return false;
        NavigableSet<ParkingSpot> parkingSpots = fetchFreeSpotListBySpotType(spot.getSpotType());
        if (!parkingSpots.contains(spot))
            return false;
        if (spot.isOccupied())
            return false;
        parkingSpots.remove(spot);
        spot.setOccupied(true);
        return true;
    }

    public ParkingSpot reserveFirst(Vehicle vehicle, ParkingSpotType spotType){
        ParkingSpot spot = peekFirstSpot(spotType);
        if (spot.canFit(vehicle.getVehicleType())){
            NavigableSet<ParkingSpot> parkingSpots = fetchFreeSpotListBySpotType(spot.getSpotType());
            if (!parkingSpots.contains(spot))
                return null;
            if (spot.isOccupied())
                return null;
            parkingSpots.remove(spot);
            spot.setOccupied(true);
            return spot;
        }
        return null;
    }

    public boolean freeSpot(ParkingSpot spot){
        if (!spotMap.containsKey(spot))
            throw new RuntimeException("invalid spot");
        NavigableSet<ParkingSpot> parkingSpots = fetchFreeSpotListBySpotType(spot.getSpotType());
        spot.setOccupied(false);
        parkingSpots.add(spot);
        return true;
    }
}
