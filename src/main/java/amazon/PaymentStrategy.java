package amazon;

public interface PaymentStrategy {

    Payment pay(PaymentRequest paymentRequest);

    PaymentMethod getPaymentMethod();
}
