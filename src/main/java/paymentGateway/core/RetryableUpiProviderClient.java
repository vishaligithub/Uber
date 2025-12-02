package paymentGateway.core;

import paymentGateway.model.PaymentRequest;
import paymentGateway.model.UpiPaymentResult;
import paymentGateway.model.UpiTransactionStatusResponse;

public class RetryableUpiProviderClient implements UpiProviderClient{

    private final UpiProviderClient providerClient;
    private final RetryPolicy retryPolicy;

    public RetryableUpiProviderClient(UpiProviderClient providerClient, RetryPolicy retryPolicy){
        this.providerClient = providerClient;
        this.retryPolicy = retryPolicy;
    }

    @Override
    public UpiPaymentResult initiatePayment(PaymentRequest request) throws Exception {
        return retryPolicy.execute(() -> providerClient.initiatePayment(request));
    }

    @Override
    public UpiTransactionStatusResponse checkTransactionStatus(String providerTxnId) {
        return providerClient.checkTransactionStatus(providerTxnId);
    }
}
