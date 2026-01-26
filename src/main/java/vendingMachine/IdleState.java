package vendingMachine;

public class IdleState implements VendingMachineState{
    @Override
    public void selectProduct(VendingMachine vm, String productId)  {
        Product product = vm.getInventory().getProduct(productId);
        if (product == null){
            throw new IllegalArgumentException("invalid product");
        }
        if (vm.getInventory().getQuantity(productId)!=0){
            vm.getSession().setProductId(productId);
            vm.setVendingMachineState(new HasSelectionState());
        }else
            throw new RuntimeException("item sold out");
    }

    @Override
    public void insertMoney(VendingMachine vm, int money) {
        throw new IllegalStateException("select item first");
    }

    @Override
    public void cancel(VendingMachine vm) {
    }

    @Override
    public void dispense(VendingMachine vm) {
        throw new IllegalStateException("select item first");
    }
}
