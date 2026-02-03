package elevator;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ElevatorContext {

    private int elevatorId;
    private int currentFloor;
    private Direction currentDirection;
    private DoorState doorState;
    private int minFloor;
    private int maxFloor;
}
