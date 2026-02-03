package amazon;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Payment {

    private String txnId;
    private String orderId;
    private double amount;
    private PaymentStatus status;
    private PaymentMethod method;
    private long createdAt;
    private long updatedAt;
}
