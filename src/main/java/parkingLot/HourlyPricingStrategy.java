package parkingLot;

import java.time.Duration;

public class HourlyPricingStrategy implements PricingStrategy{
    @Override
    public double calculateFair(Vehicle vehicle, Ticket ticket) {
            int base = 20;
        switch (vehicle.getVehicleType()){
            case BIKE: return getHours(ticket) * base;
            case CAR: return getHours(ticket) * base * (1.5);
            case TRUCK: return getHours(ticket) * base * (2);
            case EV: return getHours(ticket) * base * 1.75;
        }
        return 0;
    }

    public int getHours(Ticket ticket){
        int mins = Math.toIntExact(Duration.ofMillis(ticket.getEndTime() - ticket.getStartTime()).toMinutes());
        int hrs = (Math.max(1,mins)+59)/60;
        return hrs;
    }
}
