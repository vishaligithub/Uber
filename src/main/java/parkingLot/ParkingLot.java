package parkingLot;

import lombok.Data;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Data
public class ParkingLot {

    private List<ParkingFloor> parkingFloors;
    private SpotAssignmentStrategy spotAssignmentStrategy;
    private PricingStrategy pricingStrategy;
    private PaymentProcessor paymentProcessor;
    private final AtomicLong ticketSeq = new AtomicLong(1);


    private final Map<String, Ticket> ticketMap = new ConcurrentHashMap<>();

    public ParkingLot(List<ParkingFloor> floors, SpotAssignmentStrategy spotAssignmentStrategy,
                      PricingStrategy pricingStrategy, PaymentProcessor paymentProcessor){
        this.parkingFloors = floors;
        this.spotAssignmentStrategy = spotAssignmentStrategy;
        this.pricingStrategy = pricingStrategy;
        this.paymentProcessor = paymentProcessor;
    }

    public List<ParkingFloor> fetchFloors(){
        return parkingFloors;
    }

    public List<ParkingSpotType> fetchSupportedSpotTypes(VehicleType vehicleType){
        switch (vehicleType){
            case BIKE: return List.of(ParkingSpotType.SMALL , ParkingSpotType.MEDIUM, ParkingSpotType.LARGE);
            case CAR: return List.of(ParkingSpotType.MEDIUM, ParkingSpotType.LARGE);
            case TRUCK: return List.of( ParkingSpotType.LARGE);
            case EV : return List.of(ParkingSpotType.EV, ParkingSpotType.MEDIUM, ParkingSpotType.LARGE);
        }
        return List.of();
    }

    public Ticket park(Vehicle vehicle, String gateId){

        if (ticketMap.containsKey(vehicle.getPlateNum())){
            throw new RuntimeException("slot is already assigned to this vehicle");
        }
        SpotRef spotRef = spotAssignmentStrategy.suggestSpot(vehicle, this, gateId);
        if (spotRef==null)
            throw new RuntimeException("spot not available");
        Ticket ticket = null;
        SpotRef finalSpotRef = spotRef;
        Optional<ParkingFloor> floor = fetchFloors().stream()
                .filter(f -> f.getFloorNo() == finalSpotRef.getFloorNo()).findFirst();
        if (floor.isPresent()){
            ParkingFloor parkingFloor = floor.get();
            try {
                parkingFloor.getLock().lock();
                if (!parkingFloor.tryReserving(spotRef.getSpotId(),vehicle)){
                    ParkingSpot parkingSpot =  parkingFloor.reserveFirst(vehicle,spotRef.getSpotType());
                    if (parkingSpot == null)
                        throw new RuntimeException("spot is not available");
                    spotRef = new SpotRef(parkingSpot.getId(), vehicle, parkingFloor.getFloorNo(), parkingSpot.getSpotType());
                }
                String ticketId = "TIK-"+ticketSeq.incrementAndGet();
                ticket = new Ticket(ticketId, TicketStatus.ACTIVE, spotRef.getSpotId(), spotRef.getSpotType(),
                        floor.get().getFloorNo(), vehicle.getPlateNum(), System.currentTimeMillis(), 0);
                getTicketMap().put(vehicle.getPlateNum(), ticket);
                System.out.println( spotRef + " spot assigned for vehicle "+vehicle);
            }catch (Exception e){}
            finally {
                parkingFloor.getLock().unlock();
            }
        }
        return ticket;
    }

    public Payment unpark(Ticket ticket, Vehicle vehicle){
        if (!getTicketMap().containsKey(ticket.getVehicleNum())){
            throw new RuntimeException("invalid ticket");
        }

        synchronized (ticket.getTicketId()){
            if (ticket.getStatus().equals(TicketStatus.CLOSED))
                return new Payment("", PaymentStatus.COMPLETED, 0, ticket.getTicketId());
            if (ticket.getStatus().equals(TicketStatus.IN_PROGRESS)){
                return new Payment("", PaymentStatus.PROCESSING, 0, ticket.getTicketId());
            }
            ticket.setStatus(TicketStatus.IN_PROGRESS);
        }

        double amount = pricingStrategy.calculateFair(vehicle, ticket);

        Payment payment = paymentProcessor.processPayment(ticket, amount);

        Optional<ParkingFloor> first = getParkingFloors().stream()
                .filter(parkingFloor -> parkingFloor.getFloorNo() == ticket.getFloorNo())
                .findFirst();
        if (first.isPresent()){
            ParkingFloor floor = first.get();
            try {
                floor.getLock().lock();
                if (!floor.getSpotMap().containsKey(ticket.getSpotId())){
                    System.out.println("invalid spot");
                    return null;
                }
                ParkingSpot parkingSpot = floor.getSpotMap().get(ticket.getSpotId());
                floor.freeSpot(parkingSpot);

            }catch (Exception e){}
            finally {
                floor.getLock().unlock();
            }
        }

        return payment;
    }

}
