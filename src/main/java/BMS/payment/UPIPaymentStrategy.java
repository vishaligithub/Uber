package BMS.payment;

import BMS.models.PaymentStatus;

public class UPIPaymentStrategy implements PaymentStrategy{
    @Override
    public PaymentStatus pay() {
        return PaymentStatus.COMPLETED;
    }
}
