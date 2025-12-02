package paymentGateway.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class TransactionStatusResponse {
    private String txnId;
    private PaymentStatus status;
    private String failureReason;
    private String failureCode;
}
