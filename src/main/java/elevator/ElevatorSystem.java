package elevator;

import java.util.ArrayList;
import java.util.List;

public class ElevatorSystem {

    private List<Elevator> cars;
    private IDispatchStrategy dispatchStrategy;

    public ElevatorSystem(List<Elevator> cars,IDispatchStrategy dispatchStrategy){
        this.cars = cars;
        this.dispatchStrategy = dispatchStrategy;
    }

    public void onHallCall(HallCallRequest request){
        if (validateFloor(request)){
            List<ElevatorSnapShot> snapShots = new ArrayList<>();
            cars.forEach( car -> snapShots.add(car.snapShot()));
            int elevatorId = dispatchStrategy.chooseOptimalElevator(snapShots, request);
            System.out.println("handling hall call req to "+elevatorId);
            cars.get(elevatorId-1).onHallCallReq(request);
        }
    }

    public void onCabCall(CabCallRequest request){
        cars.get(request.getElevatorId()).onCabCallRequest(request);
    }

    boolean validateFloor(HallCallRequest request){
        return request.getFloorNo()>=0;
    }

    void tick(){
        cars.forEach(car -> car.step());
    }
}
