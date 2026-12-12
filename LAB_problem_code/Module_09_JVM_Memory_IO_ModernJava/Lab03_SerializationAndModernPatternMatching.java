import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputFilter;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.List;

public class Lab03_SerializationAndModernPatternMatching {

    static class UserSession implements Serializable {
        private static final long serialVersionUID = 1L;
        static int activeSessions = 42; // static fields are NOT serialized

        final String username;
        transient String apiSecret; // skipped by default; handled via custom writeObject/readObject

        UserSession(String username, String apiSecret) {
            this.username = username;
            this.apiSecret = apiSecret;
        }

        private void writeObject(ObjectOutputStream out) throws IOException {
            out.defaultWriteObject();
            String masked = Base64.getEncoder().encodeToString(apiSecret.getBytes(StandardCharsets.UTF_8));
            out.writeObject(masked);
        }

        private void readObject(ObjectInputStream in) throws IOException, ClassNotFoundException {
            in.defaultReadObject();
            String masked = (String) in.readObject();
            this.apiSecret = new String(Base64.getDecoder().decode(masked), StandardCharsets.UTF_8);
        }

        @Override
        public String toString() {
            return "UserSession[user=" + username + ", secret=" + apiSecret + ", active=" + activeSessions + "]";
        }
    }

    static class GatewayConfig implements Serializable {
        private static final long serialVersionUID = 1L;
        static final GatewayConfig INSTANCE = new GatewayConfig();
        final String endpoint = "https://gw.internal";

        private GatewayConfig() {}

        private Object readResolve() {
            return INSTANCE; // guarantees singleton identity after deserialization
        }
    }

    sealed interface AuditEvent permits LoginEvent, TokenEvent {}
    record LoginEvent(String user, int attempts) implements AuditEvent {}
    record TokenEvent(String user, boolean expired) implements AuditEvent {}

    static String classifyEvent(AuditEvent event) {
        return switch (event) {
            case null -> "Null event ignored";
            case LoginEvent(var u, int tries) when tries > 3 -> "ALERT: Brute-force risk for " + u + " (" + tries + " tries)";
            case LoginEvent(var u, int tries) -> "Normal login by " + u + " (attempts=" + tries + ")";
            case TokenEvent(var u, boolean exp) -> exp ? "Token expired for " + u : "Token active for " + u;
        };
    }

    public static void main(String[] args) throws IOException, ClassNotFoundException {
        System.out.println("=== 1. Custom Serialization & Singleton readResolve ===");
        UserSession original = new UserSession("asha", "sec-9988");
        byte[] serializedBytes;

        try (var bos = new ByteArrayOutputStream();
             var oos = new ObjectOutputStream(bos)) {
            oos.writeObject(original);
            oos.writeObject(GatewayConfig.INSTANCE);
            serializedBytes = bos.toByteArray();
        }

        UserSession.activeSessions = 99; // mutate static field after serialization

        try (var bis = new ByteArrayInputStream(serializedBytes);
             var ois = new ObjectInputStream(bis)) {
            // Security best practice: restrict allowed deserialization classes
            ois.setObjectInputFilter(ObjectInputFilter.Config.createFilter(
                    "Lab03_SerializationAndModernPatternMatching$*;java.lang.String;!*"));
            UserSession restored = (UserSession) ois.readObject();
            GatewayConfig restoredCfg = (GatewayConfig) ois.readObject();

            System.out.println("Restored session : " + restored);
            System.out.println("Singleton preserved (==): " + (restoredCfg == GatewayConfig.INSTANCE));
        }

        System.out.println("\n=== 2. Java 21 Record Patterns & Guarded Switch ===");
        List<AuditEvent> events = new java.util.ArrayList<>();
        events.add(new LoginEvent("asha", 1));
        events.add(new LoginEvent("intruder", 6));
        events.add(new TokenEvent("rohan", true));
        events.add(null);

        events.stream().map(Lab03_SerializationAndModernPatternMatching::classifyEvent).forEach(System.out::println);
    }
}

