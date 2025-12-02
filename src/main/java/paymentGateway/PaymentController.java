package paymentGateway;

import paymentGateway.model.PaymentRequest;
import paymentGateway.model.PaymentResult;
import paymentGateway.service.PaymentService;

public class PaymentController {

    private final  PaymentService paymentService;

    public PaymentController(PaymentService paymentService){
        this.paymentService = paymentService;
    }

    PaymentResult createPayment(PaymentRequest paymentRequest) throws Exception {
        return paymentService.createPayment(paymentRequest);
    }
}
