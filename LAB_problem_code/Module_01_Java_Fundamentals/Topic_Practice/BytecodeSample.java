// Problem 1.4: Bytecode and Platform Independence
// Write a small class with an add(int a, int b) method so its bytecode instructions (iload, iadd, ireturn) can be inspected with javap -c.

public class BytecodeSample {
    static int add(int a, int b) {
        return a + b;
    }
    public static void main(String[] args) {
        System.out.println("Sum = " + add(12, 8)); // inspect with: javap -c BytecodeSample
    }
}
