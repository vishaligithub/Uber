package BMS.service;

import BMS.models.PaymentStatus;
import BMS.models.PaymentType;
import BMS.payment.PaymentFactory;
import BMS.payment.PaymentStrategy;

public class PaymentService {

    public PaymentStatus pay(double amount, PaymentType paymentType){
        PaymentStrategy paymentStrategy = PaymentFactory.getPaymentStrategy(paymentType);
        if (paymentStrategy==null){
            return PaymentStatus.FAILED;
        }

        return paymentStrategy.pay();
    }
}
