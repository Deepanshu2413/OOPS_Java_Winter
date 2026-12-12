// Problem 9.12: Serialization and Deserialization
// Implement readResolve() on a Serializable Singleton so deserialization returns the exact same instance.

import java.io.*;
class SerSingleton implements Serializable {
    private static final long serialVersionUID = 1L;
    static final SerSingleton INSTANCE = new SerSingleton();
    private SerSingleton() {}
    private Object readResolve() { return INSTANCE; }
}
public class ReadResolveDemo {
    public static void main(String[] args) throws Exception {
        var bos = new ByteArrayOutputStream();
        try (var oos = new ObjectOutputStream(bos)) { oos.writeObject(SerSingleton.INSTANCE); }
        try (var ois = new ObjectInputStream(new ByteArrayInputStream(bos.toByteArray()))) {
            System.out.println("Same singleton: " + (ois.readObject() == SerSingleton.INSTANCE));
        }
    }
}
