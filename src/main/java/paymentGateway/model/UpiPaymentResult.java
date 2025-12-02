package paymentGateway.model;

public class UpiPaymentResult extends PaymentResult{

    public UpiPaymentResult(PaymentRequest request, PaymentStatus status, String paymentProviderTxnId){
        super(request, status, paymentProviderTxnId);
    }
}
