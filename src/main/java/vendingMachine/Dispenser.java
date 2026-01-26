package vendingMachine;

public interface Dispenser {

    void dispense(String product);
    void refund(double amount);
    void returnChange(double amount);
}
