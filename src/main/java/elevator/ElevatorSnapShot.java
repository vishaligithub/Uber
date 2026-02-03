package elevator;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.ToString;

@Data
@AllArgsConstructor
@ToString
public class ElevatorSnapShot {

    private int elevatorId;
    private int currentFloor;
    private Direction currentDirection;
    private DoorState doorState;
    private int pendingCount;

}
