package phonepe.model;

import lombok.Data;

@Data
public class Transaction {

    private String txnId;
    private String referenceId;
    private String senderVpaId;
    private String receiverVpaId;
    private double amount;
    private String currency;
    private TransactionStatus transactionStatus;
    private TransactionType transactionType;
}
