package parkingLot;

public interface SpotAssignmentStrategy {

    SpotRef suggestSpot(Vehicle v, ParkingLot lot, String gateId);
}
