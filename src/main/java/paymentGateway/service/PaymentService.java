package paymentGateway.service;

import paymentGateway.model.PaymentRequest;
import paymentGateway.model.PaymentResult;

public interface PaymentService {
    PaymentResult createPayment(PaymentRequest request) throws Exception;
}
