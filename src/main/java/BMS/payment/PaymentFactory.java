package BMS.payment;

import BMS.models.PaymentType;

public class PaymentFactory {

    public static PaymentStrategy getPaymentStrategy(PaymentType type){
        switch (type){

            case UPI -> {
                return new UPIPaymentStrategy();

            }
            case CARD -> {
                return new CardPaymentStrategy();
            }
        }
        return null;
    }
}
