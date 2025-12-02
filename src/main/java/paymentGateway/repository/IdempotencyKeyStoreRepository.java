package paymentGateway.repository;

import paymentGateway.model.Payment;

import java.util.Optional;

public interface IdempotencyKeyStoreRepository {
    Optional<Payment> getPaymentIdForKey(String idempotencyKey);
    void store(String idempotencyKey, Payment payment);
}
