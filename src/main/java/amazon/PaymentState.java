package amazon;

public class PaymentState implements OrderState{
    @Override
    public String getState() {
        return "PAYMENT_STATE";
    }

    @Override
    public void pay(Order order) {
        order.setOrderState(new ShippedState());
    }

    @Override
    public void cancel(Order order) {

    }

    @Override
    public void ship(Order order) {

    }

    @Override
    public void deliver(Order order) {

    }
}
