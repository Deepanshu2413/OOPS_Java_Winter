// Problem 8.12: Basic Introduction to Serialization
// Serialize and deserialize a Creds object with a transient token field to an in-memory byte array.

import java.io.*;
class Creds implements Serializable {
    private static final long serialVersionUID = 1L;
    String user = "asha"; transient String token = "secret";
}
public class SerMini {
    public static void main(String[] args) throws Exception {
        var bos = new ByteArrayOutputStream();
        try (var oos = new ObjectOutputStream(bos)) { oos.writeObject(new Creds()); }
        try (var ois = new ObjectInputStream(new ByteArrayInputStream(bos.toByteArray()))) {
            Creds c = (Creds) ois.readObject();
            System.out.println("user=" + c.user + ", transient token=" + c.token);
        }
    }
}
