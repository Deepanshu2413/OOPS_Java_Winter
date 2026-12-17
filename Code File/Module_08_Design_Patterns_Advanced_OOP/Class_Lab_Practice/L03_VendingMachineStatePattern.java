// Module 8 — Class Lab Q3: Implementation - Vending Machine Engine
// CodeChef URL: https://www.codechef.com/practice/course/lld/LLDPROJ01/problems/LLDPROB012
// Copy-Paste Note: Submit entire file directly on CodeChef without renaming any class.

class Codechef {
    public static void main(String[] args) {
        System.out.println("--- Booting up Vending Machine (Inventory: 2) ---");
        VendingMachine machine = new VendingMachine(2);

        System.out.println("\n[1: Happy Path]");
        machine.insertCoin();
        machine.pressButton();

        System.out.println("\n[2: Invalid Action (Eject without coin)]");
        machine.ejectCoin();

        System.out.println("\n[3: Ejecting Coin before dispense]");
        machine.insertCoin();
        machine.ejectCoin();

        System.out.println("\n[4: Buying the last item]");
        machine.insertCoin();
        machine.pressButton();

        System.out.println("\n[5: Trying to buy when sold out]");
        machine.insertCoin();
        machine.pressButton();

        System.out.println("\n[6: Refilling the machine]");
        machine.refill(5);
        machine.insertCoin();
        machine.pressButton();
    }
}

interface State {
    void insertCoin();
    void ejectCoin();
    void pressButton();
    void dispense();
    void refill(int count);
}

class VendingMachine {
    private State noCoinState;
    private State hasCoinState;
    private State dispenseState;
    private State soldOutState;
    private State currentState;
    private int inventory;

    public VendingMachine(int inventory) {
        this.noCoinState = new NoCoinState(this);
        this.hasCoinState = new HasCoinState(this);
        this.dispenseState = new DispenseState(this);
        this.soldOutState = new SoldOutState(this);
        this.inventory = inventory;
        this.currentState = (inventory > 0) ? noCoinState : soldOutState;
    }

    public void insertCoin() { currentState.insertCoin(); }
    public void ejectCoin() { currentState.ejectCoin(); }
    public void dispense() { currentState.dispense(); }
    public void pressButton() {
        currentState.pressButton();
        dispense();
    }
    public void refill(int count) { currentState.refill(count); }

    public void setState(State state) { this.currentState = state; }
    public void releaseProduct() {
        System.out.println("A product comes rolling out the slot...");
        if (inventory > 0) inventory--;
    }
    public int getInventory() { return inventory; }
    public void addInventory(int count) { this.inventory += count; }

    public State getNoCoinState() { return noCoinState; }
    public State getHasCoinState() { return hasCoinState; }
    public State getDispenseState() { return dispenseState; }
    public State getSoldOutState() { return soldOutState; }
}

class NoCoinState implements State {
    private VendingMachine machine;
    public NoCoinState(VendingMachine machine) { this.machine = machine; }

    @Override public void insertCoin() { System.out.println("Coin inserted."); machine.setState(machine.getHasCoinState()); }
    @Override public void ejectCoin() { System.out.println("You haven't inserted a coin."); }
    @Override public void pressButton() { System.out.println("You pressed the button, but there is no coin."); }
    @Override public void dispense() { System.out.println("You need to pay first."); }
    @Override public void refill(int count) {
        machine.addInventory(count);
        System.out.println("Machine refilled. Total inventory: " + machine.getInventory());
    }
}

class HasCoinState implements State {
    private VendingMachine machine;
    public HasCoinState(VendingMachine machine) { this.machine = machine; }

    @Override public void insertCoin() { System.out.println("You can't insert another coin."); }
    @Override public void ejectCoin() { System.out.println("Coin returned."); machine.setState(machine.getNoCoinState()); }
    @Override public void pressButton() { System.out.println("Button pressed..."); machine.setState(machine.getDispenseState()); }
    @Override public void dispense() { System.out.println("No product dispensed yet."); }
    @Override public void refill(int count) { System.out.println("Cannot refill during an active transaction."); }
}

class DispenseState implements State {
    private VendingMachine machine;
    public DispenseState(VendingMachine machine) { this.machine = machine; }

    @Override public void insertCoin() { System.out.println("Please wait, we're already giving you a product."); }
    @Override public void ejectCoin() { System.out.println("Sorry, you already pressed the button."); }
    @Override public void pressButton() { System.out.println("Pressing twice doesn't get you another product!"); }
    @Override public void dispense() {
        machine.releaseProduct();
        if (machine.getInventory() > 0) {
            machine.setState(machine.getNoCoinState());
        } else {
            System.out.println("Oops, out of inventory!");
            machine.setState(machine.getSoldOutState());
        }
    }
    @Override public void refill(int count) { System.out.println("Cannot refill while dispensing."); }
}

class SoldOutState implements State {
    private VendingMachine machine;
    public SoldOutState(VendingMachine machine) { this.machine = machine; }

    @Override public void insertCoin() { System.out.println("You can't insert a coin, the machine is sold out."); }
    @Override public void ejectCoin() { System.out.println("You haven't inserted a coin yet."); }
    @Override public void pressButton() { System.out.println("You pressed, but there are no products."); }
    @Override public void dispense() { System.out.println("No product dispensed."); }
    @Override public void refill(int count) {
        machine.addInventory(count);
        System.out.println("Machine refilled. Total inventory: " + machine.getInventory());
        machine.setState(machine.getNoCoinState());
    }
}
