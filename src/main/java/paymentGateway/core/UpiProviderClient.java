package paymentGateway.core;

import paymentGateway.model.PaymentRequest;
import paymentGateway.model.UpiPaymentResult;
import paymentGateway.model.UpiTransactionStatusResponse;

public interface UpiProviderClient {

    UpiPaymentResult initiatePayment(PaymentRequest request) throws Exception;
    UpiTransactionStatusResponse checkTransactionStatus(String providerTxnId);
}
