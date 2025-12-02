package phonepe.dto;


import lombok.Data;
import phonepe.model.TransactionStatus;
import phonepe.model.TransactionType;

@Data
public class UpiPaymentResponse {

    private String txnId;
    private TransactionStatus txnStatus;
    private String referenceId;
    private int userId;
    private String senderVpa;
    private String receiverVpa;
    private double amount;
    private TransactionType transactionType;
    private String failureReason;

    public UpiPaymentResponse(TransactionStatus txnStatus, String failureReason) {
        this.txnStatus = txnStatus;
        this.failureReason = failureReason;
    }

    public UpiPaymentResponse(UpiPaymentRequest request, String txnId, String referenceId){
        this.txnStatus = TransactionStatus.SUCCESS;
        this.senderVpa = request.getSenderVpa();
        this.receiverVpa = request.getReceiverVpa();
        this.amount = request.getAmount();
        this.transactionType = request.getTransactionType();
        this.txnId = txnId;
        this.referenceId = referenceId;
    }
}
