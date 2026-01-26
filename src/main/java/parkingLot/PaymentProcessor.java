package parkingLot;

public interface PaymentProcessor {

    Payment processPayment(Ticket ticket, double amount);
}
