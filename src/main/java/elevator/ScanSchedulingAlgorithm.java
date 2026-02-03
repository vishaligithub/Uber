package elevator;

import java.util.TreeSet;

public class ScanSchedulingAlgorithm implements ISchedulingAlgorithm{

    private  final TreeSet<Integer> stops = new TreeSet<>();

    @Override
    public void onNextHallCall(HallCallRequest request) {
        stops.add(request.getFloorNo());
    }

    @Override
    public void onNextCabCall(CabCallRequest request) {
        stops.add(request.getDestinationFloor());
    }

    @Override
    public Integer getNextStop(ElevatorContext context) {
        if (stops.isEmpty())
            return null;
        Direction currentDir = context.getCurrentDirection();
        int currentFloor = context.getCurrentFloor();
        if (currentDir == Direction.IDLE){

            Integer ups = stops.ceiling(currentFloor);
            Integer down = stops.floor(currentFloor);
            if (ups!=null && ups == currentFloor)return currentFloor;
            if (down!=null && down == currentFloor) return currentFloor;

            if (ups==null && down == null) {
                return null;
            }
            if (ups == null){
                context.setCurrentDirection(Direction.DOWN);
                return down;
            }
            if (down == null){
                context.setCurrentDirection(Direction.UP);
                return ups;
            }

            int du = Math.abs(ups-currentFloor);
            int dd = Math.abs(down-currentFloor);

            if (du<dd){
                context.setCurrentDirection(Direction.UP);
                return ups;
            }else {
                context.setCurrentDirection(Direction.DOWN);
                return down;
            }
        }

        if (currentDir == Direction.UP){
            Integer next = stops.ceiling(currentFloor);
            if (next !=null && next == currentFloor)
                return currentFloor;
            next = stops.ceiling(currentFloor+1);
            if (next!=null) return next;
            context.setCurrentDirection(Direction.DOWN);
            return stops.floor(currentFloor-1);
        }else {
            Integer next = stops.floor(currentFloor);
            if (next!=null && next == currentFloor)
                return next;
            next = stops.floor(currentFloor-1);
            if (next!=null) return next;
            context.setCurrentDirection(Direction.UP);
            return stops.ceiling(currentFloor+1);
        }

    }

    @Override
    public void onArrived(ElevatorContext context, int floor) {
        stops.remove(floor);
        if (stops.isEmpty())
            context.setCurrentDirection(Direction.IDLE);
    }

    @Override
    public int pendingCount() {
        return stops.size();
    }
}
