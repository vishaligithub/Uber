package paymentGateway.model;

import lombok.Data;
import lombok.ToString;

@Data
@ToString
public class Payment {

    private String id;
    private String merchantId;
    private String orderId;
    private String userId;

    private PaymentMethodDetails paymentMethodDetails;
    private PaymentStatus paymentStatus;
    private String paymentProviderTxnId;

    private double amount;
    private String currency;

    private String failedReason;
    private String failureCode;

    private int attemptNo;

    private long createdAt;
    private long updatedAt;


}
