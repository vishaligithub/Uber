package elevator;

import java.util.List;

public interface IDispatchStrategy {

    int chooseOptimalElevator(List<ElevatorSnapShot> elevators, HallCallRequest request);
}
