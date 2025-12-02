package paymentGateway.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class UpiPaymentMethodDetails implements PaymentMethodDetails{

    private UPIClient upiClient;
    private String vpaAddress;
    private String note;


    @Override
    public PaymentMethod getPaymentMethod() {
        return PaymentMethod.UPI;
    }
}
