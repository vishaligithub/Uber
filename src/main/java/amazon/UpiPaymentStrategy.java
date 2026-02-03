package amazon;

import java.util.UUID;

public class UpiPaymentStrategy implements PaymentStrategy{

    @Override
    public Payment pay(PaymentRequest request) {
        String txnId = UUID.randomUUID().toString();
        return new Payment(txnId, request.getOrderId(), request.getAmount(),
                PaymentStatus.COMPLETED,request.getPaymentMethod(),
                System.currentTimeMillis(), System.currentTimeMillis());
    }

    @Override
    public PaymentMethod getPaymentMethod() {
        return PaymentMethod.UPI;
    }
}
