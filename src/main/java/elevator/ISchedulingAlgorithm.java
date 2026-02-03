package elevator;

public interface ISchedulingAlgorithm {

    void onNextHallCall(HallCallRequest request);
    void onNextCabCall(CabCallRequest request);
    Integer getNextStop(ElevatorContext context);
    void onArrived(ElevatorContext context, int floor);
    int pendingCount();
}
