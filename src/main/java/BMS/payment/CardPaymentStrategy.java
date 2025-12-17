package BMS.payment;

import BMS.models.PaymentStatus;

public class CardPaymentStrategy implements PaymentStrategy{
    @Override
    public PaymentStatus pay() {
        return PaymentStatus.COMPLETED;
    }
}
