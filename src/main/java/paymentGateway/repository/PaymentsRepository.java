package paymentGateway.repository;

import paymentGateway.model.Payment;

import java.util.List;

public interface PaymentsRepository {

    void save(Payment payment);
    Payment findById(String internalId);
    List<Payment> fetchAllPendingTxns();
}
