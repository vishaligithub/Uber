package paymentGateway.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class PaymentRequest {

    private String merchantId;
    private String orderId;
    private String userId;
    private PaymentMethod paymentMethod;
    private double amount;
    private String currency;
    private PaymentMethodDetails paymentMethodDetails;
}
