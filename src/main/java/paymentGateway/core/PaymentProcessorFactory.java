package paymentGateway.core;

import paymentGateway.model.PaymentMethod;
import paymentGateway.model.PaymentMethodDetails;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PaymentProcessorFactory {

    private final Map<PaymentMethod, PaymentProcessor> processors = new HashMap<>();

    public PaymentProcessorFactory(List<PaymentProcessor> processorList) {
        processorList.forEach(p -> processors.put(p.getSupportedMethod(), p));
    }

    public PaymentProcessor getProcessor(PaymentMethodDetails methodDetails) {
        return processors.get(methodDetails.getPaymentMethod());
    }

}
