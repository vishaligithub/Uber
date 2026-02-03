package elevator;

import java.util.List;

public class DispatchStrategy implements IDispatchStrategy{
    @Override
    public int chooseOptimalElevator(List<ElevatorSnapShot> elevators, HallCallRequest request) {

        int bestID = elevators.get(0).getElevatorId();
        int bestScore = Integer.MAX_VALUE;

        for (ElevatorSnapShot snapShot : elevators){
            int score = score(snapShot, request);
            if (score<bestScore){
                bestScore = score;
                bestID = snapShot.getElevatorId();
            }
        }

        return bestID;
    }

    private int score(ElevatorSnapShot snapShot, HallCallRequest request){

        int dist = Math.abs(snapShot.getCurrentFloor()- request.getFloorNo());

        boolean towards = (request.getDirection() == Direction.UP
                && snapShot.getCurrentDirection() == Direction.UP
                && request.getFloorNo()>= snapShot.getCurrentFloor()) ||
                (request.getDirection() == Direction.DOWN
                        && snapShot.getCurrentDirection() == Direction.DOWN
                        && request.getFloorNo()<= snapShot.getCurrentFloor());

        long penality = 0;
        if (snapShot.getCurrentDirection().equals(Direction.IDLE)){
            penality +=0;
        }else if (towards){
            penality +=0;
        }else {
            penality +=1000;
        }
        penality+= snapShot.getPendingCount() * 10L;

        return Math.toIntExact(dist + penality);
    }
}
