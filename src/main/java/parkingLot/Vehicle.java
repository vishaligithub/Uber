package parkingLot;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.ToString;

@Data
@AllArgsConstructor
@ToString
public class Vehicle {

    private String plateNum;
    private VehicleType vehicleType;
}
