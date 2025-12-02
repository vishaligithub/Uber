package paymentGateway.core;

import paymentGateway.model.*;

public class UpiPaymentProcessor implements PaymentProcessor{

    @Override
    public PaymentMethod getSupportedMethod() {
        return PaymentMethod.UPI;
    }

    @Override
    public PaymentResult process(PaymentRequest request) throws Exception {
        UpiPaymentMethodDetails details = (UpiPaymentMethodDetails) request.getPaymentMethodDetails();
        UpiProviderClient client = UpiProviderFactory.getInstance().getRetriableProviderClient(details.getUpiClient());
        RetryableUpiProviderClient retryableUpiProviderClient = new RetryableUpiProviderClient(client,
                new LinearAttemptRetryPolicy(3,1000));
        return retryableUpiProviderClient.initiatePayment(request);
    }

    @Override
    public UpiTransactionStatusResponse checkTxnStatus(Payment payment) {
        UpiPaymentMethodDetails details = (UpiPaymentMethodDetails) payment.getPaymentMethodDetails();
        UpiProviderClient client = UpiProviderFactory.getInstance().getRetriableProviderClient(details.getUpiClient());
        RetryableUpiProviderClient retryableUpiProviderClient = new RetryableUpiProviderClient(client,
                new LinearAttemptRetryPolicy(3,1000));
        return retryableUpiProviderClient.checkTransactionStatus(payment.getPaymentProviderTxnId());
    }


}
