package vendingMachine;

public class HasSelectionState implements VendingMachineState{
    @Override
    public void selectProduct(VendingMachine vm, String productId)  {
        Product product = vm.getInventory().getProduct(productId);
        if (product == null){
            throw new IllegalArgumentException("invalid product");
        }
        if (vm.getInventory().getQuantity(productId)!=0){
            vm.getSession().setProductId(productId);
        }else
            throw new RuntimeException("item sold out");
    }

    @Override
    public void insertMoney(VendingMachine vm, int money) {
        if (money>0){
            Session session = vm.getSession();
            session.setInsertedAmount(session.getInsertedAmount()+money);
            if (vm.getInventory().getProduct(vm.getSession().getProductId()).getPrice() <= session.getInsertedAmount()){
                vm.setVendingMachineState(new DispenseState());
                vm.dispense();
            }

        }
    }

    @Override
    public void cancel(VendingMachine vm) {
        vm.resetSession();
        vm.setVendingMachineState(new IdleState());
    }

    @Override
    public void dispense(VendingMachine vm) {
        throw new IllegalStateException("insert enough money");
    }
}
