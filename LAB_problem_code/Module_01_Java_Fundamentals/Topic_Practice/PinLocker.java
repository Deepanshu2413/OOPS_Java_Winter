// Problem 1.14: Access Modifiers
// Create a PinLocker class with a private pin field and public methods verifyPin(int) and changePin(int oldPin, int newPin).

public class PinLocker {
    private int pin = 1234; // inaccessible directly outside PinLocker
    public boolean verifyPin(int input) { return this.pin == input; }
    public boolean changePin(int oldPin, int newPin) {
        if (!verifyPin(oldPin)) return false;
        this.pin = newPin;
        return true;
    }
    public static void main(String[] args) {
        PinLocker locker = new PinLocker();
        System.out.println("Changed: " + locker.changePin(1234, 5678));
    }
}
