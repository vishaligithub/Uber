package paymentGateway.core;

import paymentGateway.model.*;

public interface PaymentProcessor {

    PaymentMethod getSupportedMethod();
    PaymentResult process(PaymentRequest request) throws Exception;
    TransactionStatusResponse checkTxnStatus(Payment payment);

}
