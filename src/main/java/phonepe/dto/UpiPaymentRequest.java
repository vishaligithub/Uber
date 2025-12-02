package phonepe.dto;

import lombok.Data;
import phonepe.model.TransactionType;

@Data
public class UpiPaymentRequest {

    private String senderVpa;
    private String receiverVpa;
    private String note;
    private long amount;
    private String currency;
    private int upiPin;
    private TransactionType transactionType;


}
