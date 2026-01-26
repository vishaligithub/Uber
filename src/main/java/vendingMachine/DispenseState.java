package vendingMachine;

public class DispenseState implements VendingMachineState{
    @Override
    public void selectProduct(VendingMachine vm, String productId) {
        throw new IllegalStateException("Dispensing is in progress");
    }

    @Override
    public void insertMoney(VendingMachine vm, int money) {
        throw new IllegalStateException("Dispensing is in progress");
    }

    @Override
    public void cancel(VendingMachine vm) {
        throw new IllegalStateException("item cannot be cancelled now");
    }

    @Override
    public void dispense(VendingMachine vm) {

        Session session = vm.getSession();
        //check for inventory
        if (vm.getInventory().getQuantity(session.getProductId())<=0){
            vm.getDispenser().refund(session.getInsertedAmount());
            vm.resetSession();
            vm.setVendingMachineState(new IdleState());
        }

        double change = session.getInsertedAmount() - vm.getInventory().getProduct(session.getProductId()).getPrice();
        //add to cash reserve
        vm.addToCashReserve(session.getInsertedAmount());

        if (!vm.canReturnChange(change)){
            //decrement from cash reserve
            vm.addToCashReserve(-session.getInsertedAmount());
            //refund
            vm.getDispenser().refund(session.getInsertedAmount());
            //reset state, session
            vm.resetSession();
            vm.setVendingMachineState(new IdleState());
        }

        //return change
        vm.returnChange(change);
        //reduce quantity
        vm.getInventory().reduceQuantity(session.getQty(), session.getProductId());
        //dispense item
        vm.getDispenser().dispense(session.getProductId());
        //reset to idle state
        vm.setVendingMachineState(new IdleState());
        //reset session
        vm.resetSession();

    }
}
