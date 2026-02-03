package elevator;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CabCallRequest {
    private int destinationFloor;
    private int elevatorId;
}
