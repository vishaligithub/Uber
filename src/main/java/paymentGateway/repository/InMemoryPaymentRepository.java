package paymentGateway.repository;

import paymentGateway.model.Payment;
import paymentGateway.model.PaymentStatus;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryPaymentRepository implements PaymentsRepository{

    private static final Map<String, Payment> paymentMap = new ConcurrentHashMap<>();

    @Override
    public void save(Payment payment) {
        paymentMap.put(payment.getId(), payment);
    }

    @Override
    public Payment findById(String internalId) {
        return paymentMap.get(internalId);
    }

    @Override
    public List<Payment> fetchAllPendingTxns() {
        return paymentMap.values().stream().filter( payment -> payment.getPaymentStatus().equals(PaymentStatus.PENDING)).toList();
    }

}
