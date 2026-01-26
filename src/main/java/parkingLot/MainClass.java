package parkingLot;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;

public class MainClass {
    public static void main(String[] args) {
        Comparator<ParkingSpot> comparator = Comparator.comparing(ParkingSpot::getId);

        Vehicle vehicle = new Vehicle("11", VehicleType.CAR);

        ParkingFloor floor1 = new ParkingFloor(1, comparator);
        floor1.addSpot(new ParkingSpot("F1-01", ParkingSpotType.EV, false,1, new HashMap<>()));
        floor1.addSpot(new ParkingSpot("F1-02", ParkingSpotType.SMALL, false,1, new HashMap<>()));
        floor1.addSpot(new ParkingSpot("F1-03", ParkingSpotType.MEDIUM, false,1, new HashMap<>()));
        floor1.addSpot(new ParkingSpot("F1-04", ParkingSpotType.LARGE, false,1, new HashMap<>()));

        ParkingFloor floor2 = new ParkingFloor(2, comparator);
        floor2.addSpot(new ParkingSpot("F2-01", ParkingSpotType.EV, false,2, new HashMap<>()));
        floor2.addSpot(new ParkingSpot("F2-02", ParkingSpotType.SMALL, false,2, new HashMap<>()));
        floor2.addSpot(new ParkingSpot("F2-03", ParkingSpotType.MEDIUM, false,2, new HashMap<>()));
        floor2.addSpot(new ParkingSpot("F2-04", ParkingSpotType.LARGE, false,2, new HashMap<>()));

        List<ParkingFloor> parkingFloors = new ArrayList<>();
        parkingFloors.add(floor2);
        parkingFloors.add(floor1);

        ParkingLot parkingLot = new ParkingLot(parkingFloors, new BestFitLowestFloorStrategy(),
                new HourlyPricingStrategy(), new DummyPaymentProcessor());
        Ticket ticket = parkingLot.park(vehicle, "gate1");
        System.out.println(ticket);
        Payment payment = parkingLot.unpark(ticket, vehicle);
        System.out.println(payment);
    }

}
