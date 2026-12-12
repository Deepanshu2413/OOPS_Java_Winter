import java.util.HashMap;
import java.util.Map;

public class Lab03_VendingMachineLLD {

    enum Coin {
        FIVE(5), TEN(10), TWENTY(20), FIFTY(50);
        final int value;
        Coin(int value) { this.value = value; }
    }

    record Item(String code, String name, int price) {}

    static class Slot {
        final Item item;
        private int quantity;

        Slot(Item item, int quantity) {
            this.item = item;
            this.quantity = quantity;
        }

        int getQuantity() { return quantity; }
        void decrement() { quantity--; }
        void restock(int added) { quantity += added; }
    }

    static class OutOfStockException extends Exception {
        OutOfStockException(String msg) { super(msg); }
    }

    static class InsufficientFundsException extends Exception {
        final int shortBy;
        InsufficientFundsException(String msg, int shortBy) {
            super(msg);
            this.shortBy = shortBy;
        }
    }

    interface PricingStrategy {
        int effectivePrice(Item item);
    }

    static class RegularPricing implements PricingStrategy {
        @Override public int effectivePrice(Item item) { return item.price(); }
    }

    static class HappyHourDiscountPricing implements PricingStrategy {
        @Override public int effectivePrice(Item item) { return (int) Math.round(item.price() * 0.8); }
    }

    interface VendingState {
        void selectItem(VendingMachine vm, String code) throws OutOfStockException;
        void insertCoin(VendingMachine vm, Coin coin);
        void dispense(VendingMachine vm) throws InsufficientFundsException;
        int cancelAndRefund(VendingMachine vm);
    }

    static class IdleState implements VendingState {
        @Override
        public void selectItem(VendingMachine vm, String code) throws OutOfStockException {
            Slot slot = vm.slots.get(code);
            if (slot == null) throw new IllegalArgumentException("Unknown code: " + code);
            if (slot.getQuantity() <= 0) throw new OutOfStockException(slot.item.name() + " is out of stock");
            vm.selectedSlot = slot;
            vm.setState(new HasMoneyState());
            System.out.println("  Selected: " + slot.item.name() + " (effective price="
                    + vm.pricingStrategy.effectivePrice(slot.item) + ")");
        }

        @Override public void insertCoin(VendingMachine vm, Coin coin) {
            throw new IllegalStateException("Select an item before inserting coins.");
        }

        @Override public void dispense(VendingMachine vm) {
            throw new IllegalStateException("Select an item and insert coins first.");
        }

        @Override public int cancelAndRefund(VendingMachine vm) { return 0; }
    }

    static class HasMoneyState implements VendingState {
        @Override public void selectItem(VendingMachine vm, String code) {
            throw new IllegalStateException("Item already selected. Cancel first to change.");
        }

        @Override public void insertCoin(VendingMachine vm, Coin coin) {
            vm.insertedBalance += coin.value;
            System.out.println("  Inserted " + coin.value + " -> balance=" + vm.insertedBalance);
        }

        @Override
        public void dispense(VendingMachine vm) throws InsufficientFundsException {
            int price = vm.pricingStrategy.effectivePrice(vm.selectedSlot.item);
            if (vm.insertedBalance < price) {
                throw new InsufficientFundsException("Need more coins", price - vm.insertedBalance);
            }
            vm.setState(new DispensingState());
            vm.currentState.dispense(vm);
        }

        @Override
        public int cancelAndRefund(VendingMachine vm) {
            int refund = vm.insertedBalance;
            vm.resetSelection();
            vm.setState(new IdleState());
            System.out.println("  Cancelled. Refunded: " + refund);
            return refund;
        }
    }

    static class DispensingState implements VendingState {
        @Override public void selectItem(VendingMachine vm, String code) {
            throw new IllegalStateException("Dispensing in progress.");
        }
        @Override public void insertCoin(VendingMachine vm, Coin coin) {
            throw new IllegalStateException("Dispensing in progress.");
        }

        @Override
        public void dispense(VendingMachine vm) {
            Slot slot = vm.selectedSlot;
            int price = vm.pricingStrategy.effectivePrice(slot.item);
            int change = vm.insertedBalance - price;
            slot.decrement();
            System.out.printf("  Dispensed %s | Change returned: %d | Remaining stock: %d%n",
                    slot.item.name(), change, slot.getQuantity());
            vm.resetSelection();
            vm.setState(new IdleState());
        }

        @Override public int cancelAndRefund(VendingMachine vm) {
            throw new IllegalStateException("Cannot cancel while dispensing.");
        }
    }

    static class VendingMachine {
        final Map<String, Slot> slots = new HashMap<>();
        PricingStrategy pricingStrategy = new RegularPricing();
        VendingState currentState = new IdleState();
        Slot selectedSlot;
        int insertedBalance = 0;

        void addSlot(Item item, int qty) { slots.put(item.code(), new Slot(item, qty)); }
        void setPricingStrategy(PricingStrategy strategy) { this.pricingStrategy = strategy; }
        void setState(VendingState state) { this.currentState = state; }
        void resetSelection() { this.selectedSlot = null; this.insertedBalance = 0; }

        synchronized void selectItem(String code) throws OutOfStockException { currentState.selectItem(this, code); }
        synchronized void insertCoin(Coin coin) { currentState.insertCoin(this, coin); }
        synchronized void dispense() throws InsufficientFundsException { currentState.dispense(this); }
        synchronized int cancel() { return currentState.cancelAndRefund(this); }
    }

    public static void main(String[] args) {
        VendingMachine vm = new VendingMachine();
        vm.addSlot(new Item("A1", "Cold Coffee", 45), 1);
        vm.addSlot(new Item("B2", "Energy Bar", 30), 2);

        System.out.println("=== 1. Normal Purchase with Change ===");
        try {
            vm.selectItem("A1");
            vm.insertCoin(Coin.FIFTY);
            vm.dispense();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("\n=== 2. OutOfStockException Check ===");
        try {
            vm.selectItem("A1");
        } catch (OutOfStockException e) {
            System.out.println("Caught OutOfStockException: " + e.getMessage());
        }

        System.out.println("\n=== 3. InsufficientFunds & Cancel Refund ===");
        try {
            vm.selectItem("B2");
            vm.insertCoin(Coin.TWENTY);
            vm.dispense();
        } catch (InsufficientFundsException e) {
            System.out.println("Caught InsufficientFundsException (short by " + e.shortBy + ")");
            vm.cancel();
        } catch (OutOfStockException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("\n=== 4. Happy Hour Discount Strategy Purchase ===");
        try {
            vm.setPricingStrategy(new HappyHourDiscountPricing()); // 30 * 0.8 = 24
            vm.selectItem("B2");
            vm.insertCoin(Coin.TWENTY);
            vm.insertCoin(Coin.FIVE);
            vm.dispense();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

