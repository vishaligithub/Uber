package elevator;

import java.util.List;

public class MainClass {
    public static void main(String[] args) {
        Elevator e1 = new Elevator(new ElevatorContext(1,4,
                Direction.UP,DoorState.OPEN, 0, 10), new ScanSchedulingAlgorithm());

        Elevator e2= new Elevator(new ElevatorContext(2,5,
                Direction.DOWN,DoorState.OPEN, 0, 10), new ScanSchedulingAlgorithm());

        Elevator e3= new Elevator(new ElevatorContext(3,7,
                Direction.IDLE,DoorState.OPEN, 0, 10), new ScanSchedulingAlgorithm());
        List<Elevator> elevators = List.of(e1, e2, e3);

        ElevatorSystem system = new ElevatorSystem(elevators, new DispatchStrategy());

        system.onHallCall(new HallCallRequest(2, Direction.UP));
        system.onHallCall(new HallCallRequest(3, Direction.UP));
        system.onHallCall(new HallCallRequest(5, Direction.DOWN));
        system.onHallCall(new HallCallRequest(7, Direction.DOWN));


        system.onCabCall(new CabCallRequest(4,1));
        system.onCabCall(new CabCallRequest(9,2));

        for (int t = 0; t< 20; t++){
            system.tick();
            for (Elevator car: elevators){
                ElevatorSnapShot snapShot = car.snapShot();
                System.out.println(snapShot);
            }
        }

    }
}
