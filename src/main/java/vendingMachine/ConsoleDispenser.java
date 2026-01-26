package vendingMachine;

public class ConsoleDispenser implements Dispenser{
    @Override
    public void dispense(String product) {
        System.out.println("dispensed product "+product);
    }

    @Override
    public void refund(double amount) {
        if (amount>0)
            System.out.println("amount refunded "+amount);
    }

    @Override
    public void returnChange(double amount) {
        if (amount>0)
            System.out.println("amount returned "+amount);
    }
}
