package parkingLot;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class SpotRef {

    private String spotId;
    private Vehicle vehicle;
    private int floorNo;
    private ParkingSpotType spotType;
}
