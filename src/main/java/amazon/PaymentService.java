package amazon;

import java.util.Objects;

public class PaymentService {

    public Payment  pay(PaymentRequest request){
        return Objects.requireNonNull(PaymentProcessorFactory.getPaymentStrategy(request)).pay(request);
    }
}
