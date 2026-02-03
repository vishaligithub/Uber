package elevator;

import lombok.Data;

@Data
public class Elevator {

    private ElevatorContext context;
    private ISchedulingAlgorithm scheduler;

    private final Object lock = new Object();

    public Elevator(ElevatorContext context, ISchedulingAlgorithm scheduler){
        this.context = context;
        this.scheduler = scheduler;
    }

    public ElevatorSnapShot snapShot(){
        synchronized (lock){
            return new ElevatorSnapShot(context.getElevatorId(),
                    context.getCurrentFloor(),
                    context.getCurrentDirection(),
                    context.getDoorState(),
                    scheduler.pendingCount());
        }
    }

    public void onHallCallReq(HallCallRequest request){
        synchronized (lock){
            scheduler.onNextHallCall(request);
        }
    }

    public void onCabCallRequest(CabCallRequest request){
        synchronized (lock){
            scheduler.onNextCabCall(request);
        }
    }

    public void step(){

        synchronized (lock){
            Integer nextStop = scheduler.getNextStop(context);

            if (nextStop == null){
                context.setCurrentDirection(Direction.IDLE);
                return;
            }
            if (nextStop == context.getCurrentFloor()){
                scheduler.onArrived(context, nextStop);
                context.setDoorState(DoorState.OPEN);
                context.setDoorState(DoorState.CLOSED);
                return;
            }else if (nextStop > context.getCurrentFloor()){
                context.setCurrentDirection(Direction.UP);
                context.setCurrentFloor(context.getCurrentFloor()+1);
            }else {
                context.setCurrentDirection(Direction.DOWN);
                context.setCurrentFloor(context.getCurrentFloor()-1);
            }
        }
    }
}
