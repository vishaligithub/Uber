package vendingMachine;

public interface VendingMachineState {

    void selectProduct(VendingMachine vm , String productId);
    void insertMoney(VendingMachine vm, int money);
    void cancel(VendingMachine vm);
    void dispense(VendingMachine vm);
}
