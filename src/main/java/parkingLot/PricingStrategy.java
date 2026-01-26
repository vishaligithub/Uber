package parkingLot;

public interface PricingStrategy {

    double calculateFair(Vehicle vehicle, Ticket ticket);
}
