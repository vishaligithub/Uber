package amazon;

import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class PaymentRequest {

    private String orderId;
    private double amount;
    private PaymentMethod paymentMethod;
}
