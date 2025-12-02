package paymentGateway.model;

public class UpiTransactionStatusResponse extends TransactionStatusResponse{

    public UpiTransactionStatusResponse(String txnId, PaymentStatus status){
        super(txnId,status,"","");
    }
}
