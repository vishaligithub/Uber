package BMS.payment;

import BMS.models.PaymentStatus;

public interface PaymentStrategy {

    PaymentStatus pay();
}
