package vendingMachine;

public class VendingMachine {

    private final Inventory inventory;
    private final Dispenser dispenser;

    Session session = new Session();
    VendingMachineState vendingMachineState = new IdleState();
    double cashReserve = 0;

    public VendingMachine(Inventory inventory, Dispenser dispenser){
        this.inventory = inventory;
        this.dispenser = dispenser;
    }

    public Inventory getInventory() {
        return inventory;
    }

    public Dispenser getDispenser() {
        return dispenser;
    }

    public Session getSession() {
        return session;
    }

    public void setSession(Session session) {
        this.session = session;
    }

    public VendingMachineState getVendingMachineState() {
        return vendingMachineState;
    }

    public void setVendingMachineState(VendingMachineState vendingMachineState) {
        this.vendingMachineState = vendingMachineState;
    }

    public void resetSession(){
        session = new Session();
    }

    public void  dispense(){
        vendingMachineState.dispense(this);
    }

    public void selectItem(String productId){
        vendingMachineState.selectProduct(this, productId);
    }

    public void insertMoney(int money){
        vendingMachineState.insertMoney(this, money);
    }

    public void cancel(){
        vendingMachineState.cancel(this);
    }

    public double getCashReserve() {
        return cashReserve;
    }

    public void setCashReserve(double cashReserve) {
        this.cashReserve = cashReserve;
    }

    public void addToCashReserve(double amount){
        this.cashReserve +=  amount;
    }

    public boolean canReturnChange(double change){
        return change<=cashReserve;
    }

    public void returnChange(double change){
        addToCashReserve(-change);
        dispenser.returnChange(change);
    }

    public static void main(String[] args) {
        Product product1 = new Product("id1","toothpaste",125.0);
        Product product2 = new Product("id2","brush",15.0);
        Product product3 = new Product("id3","towel",55.0);

       Inventory inventoryObj = new Inventory();
       inventoryObj.addProduct(product1);
       inventoryObj.addProduct(product2);
       inventoryObj.addProduct(product3);

       VendingMachine vendingMachine = new VendingMachine(inventoryObj, new ConsoleDispenser());
       vendingMachine.selectItem(product1.getId());
       vendingMachine.insertMoney(100);
       vendingMachine.insertMoney(20);
        vendingMachine.insertMoney(20);

        vendingMachine.dispense();

    }
}



