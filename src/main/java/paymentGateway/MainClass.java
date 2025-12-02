package paymentGateway;

import paymentGateway.core.*;
import paymentGateway.model.*;
import paymentGateway.repository.IdempotencyKeyStoreRepository;
import paymentGateway.repository.InMemoryIdempotencyKeyStoreRepository;
import paymentGateway.repository.InMemoryPaymentRepository;
import paymentGateway.repository.PaymentsRepository;
import paymentGateway.service.PaymentService;
import paymentGateway.service.PaymentServiceImpl;

import java.util.List;

public class MainClass {

    public static void main(String[] args) throws Exception {
        UpiProviderFactory.initialize(new LinearAttemptRetryPolicy(3,1000));
        PaymentsRepository paymentRepository = new InMemoryPaymentRepository();
        IdempotencyKeyStoreRepository idempotencyKeyStoreRepository = new InMemoryIdempotencyKeyStoreRepository();
        PaymentProcessor upi = new UpiPaymentProcessor();
        PaymentProcessorFactory factory = new PaymentProcessorFactory(List.of(upi));
        PaymentService paymentService = new PaymentServiceImpl(paymentRepository, idempotencyKeyStoreRepository, factory);
        PaymentAsyncReconciliationScheduler scheduler = new PaymentAsyncReconciliationScheduler(paymentRepository,
                idempotencyKeyStoreRepository, factory);
        scheduler.start();
        PaymentResult result = paymentService.createPayment(getRequest());
        System.out.println(result);
    }

    public static PaymentRequest getRequest(){
        PaymentMethodDetails upiPaymentMethodDetails = new UpiPaymentMethodDetails(UPIClient.PHONEPE, "vishalireddy@axl","food");
        return new PaymentRequest("Zomato","order1","user1",
                PaymentMethod.UPI,30.0,"INR",upiPaymentMethodDetails);

    }
}
