package parkingLot;

import java.util.UUID;

public class DummyPaymentProcessor implements PaymentProcessor{

    @Override
    public Payment processPayment(Ticket ticket, double amount) {
        return new Payment(UUID.randomUUID().toString(), PaymentStatus.COMPLETED, amount, ticket.getTicketId());
    }
}
