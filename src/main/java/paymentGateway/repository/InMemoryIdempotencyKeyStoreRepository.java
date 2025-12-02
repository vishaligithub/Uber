package paymentGateway.repository;

import paymentGateway.model.Payment;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryIdempotencyKeyStoreRepository implements IdempotencyKeyStoreRepository{

    private static final Map<String, Payment> idempotencyKeyMap = new ConcurrentHashMap<>();


    @Override
    public Optional<Payment> getPaymentIdForKey(String idempotencyKey) {
        return Optional.ofNullable(idempotencyKeyMap.get(idempotencyKey));
    }

    @Override
    public void store(String idempotencyKey, Payment payment) {
        idempotencyKeyMap.put(idempotencyKey,payment);
    }
}
