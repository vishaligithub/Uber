package amazon;

public class PaymentProcessorFactory {

    static PaymentStrategy getPaymentStrategy(PaymentRequest request){
        switch (request.getPaymentMethod()){
            case UPI -> {
                return new UpiPaymentStrategy();
            }
            default ->
            {
                return null;
            }
        }
    }
}
