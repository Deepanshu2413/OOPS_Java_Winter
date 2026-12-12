public class Lab01_CreationalPatternsSuite {

    // 1a. Thread-safe Bill Pugh Holder Singleton
    static class AppConfig {
        private final String env = "PRODUCTION";

        private AppConfig() {}

        private static class Holder {
            private static final AppConfig INSTANCE = new AppConfig();
        }

        static AppConfig getInstance() {
            return Holder.INSTANCE;
        }

        String getEnv() { return env; }
    }

    // 1b. Enum Singleton (safe against reflection and serialization)
    enum MetricsRegistry {
        INSTANCE;
        private int count = 0;

        void record() { count++; }
        int total() { return count; }
    }

    // 2. Factory Method
    interface Notification {
        void send(String msg);
    }

    static class EmailNotification implements Notification {
        @Override public void send(String msg) { System.out.println("[EMAIL] " + msg); }
    }

    static class SmsNotification implements Notification {
        @Override public void send(String msg) { System.out.println("[SMS]   " + msg); }
    }

    static class PushNotification implements Notification {
        @Override public void send(String msg) { System.out.println("[PUSH]  " + msg); }
    }

    static class NotificationFactory {
        static Notification create(String type) {
            return switch (type.toUpperCase()) {
                case "EMAIL" -> new EmailNotification();
                case "SMS" -> new SmsNotification();
                case "PUSH" -> new PushNotification();
                default -> throw new IllegalArgumentException("Unknown channel: " + type);
            };
        }
    }

    // 3. Abstract Factory
    interface Button { void render(); }
    interface Checkbox { void render(); }
    interface UiFactory { Button createButton(); Checkbox createCheckbox(); }

    static class DarkFactory implements UiFactory {
        @Override public Button createButton() { return () -> System.out.println("  Dark Button"); }
        @Override public Checkbox createCheckbox() { return () -> System.out.println("  Dark Checkbox"); }
    }

    static class LightFactory implements UiFactory {
        @Override public Button createButton() { return () -> System.out.println("  Light Button"); }
        @Override public Checkbox createCheckbox() { return () -> System.out.println("  Light Checkbox"); }
    }

    // 4. Builder Pattern (immutable product)
    static final class HttpRequestSpec {
        private final String method;
        private final String url;
        private final int timeoutMs;
        private final boolean keepAlive;

        private HttpRequestSpec(Builder b) {
            this.method = b.method;
            this.url = b.url;
            this.timeoutMs = b.timeoutMs;
            this.keepAlive = b.keepAlive;
        }

        static Builder builder(String url) { return new Builder(url); }

        static class Builder {
            private final String url;
            private String method = "GET";
            private int timeoutMs = 3000;
            private boolean keepAlive = true;

            private Builder(String url) { this.url = url; }
            Builder method(String m) { this.method = m; return this; }
            Builder timeoutMs(int t) { this.timeoutMs = t; return this; }
            Builder keepAlive(boolean k) { this.keepAlive = k; return this; }

            HttpRequestSpec build() {
                if (url == null || url.isBlank()) {
                    throw new IllegalStateException("URL cannot be blank");
                }
                return new HttpRequestSpec(this);
            }
        }

        @Override
        public String toString() {
            return method + " " + url + " (timeout=" + timeoutMs + "ms, keepAlive=" + keepAlive + ")";
        }
    }

    public static void main(String[] args) {
        System.out.println("=== 1. Singletons ===");
        System.out.println("Same AppConfig instance: " + (AppConfig.getInstance() == AppConfig.getInstance())
                + " | env=" + AppConfig.getInstance().getEnv());
        MetricsRegistry.INSTANCE.record();
        MetricsRegistry.INSTANCE.record();
        System.out.println("Enum Singleton metrics count: " + MetricsRegistry.INSTANCE.total());

        System.out.println("\n=== 2. Factory Method ===");
        NotificationFactory.create("SMS").send("OTP: 482910");
        NotificationFactory.create("EMAIL").send("Welcome aboard!");

        System.out.println("\n=== 3. Abstract Factory ===");
        UiFactory ui = new DarkFactory();
        ui.createButton().render();
        ui.createCheckbox().render();

        System.out.println("\n=== 4. Builder ===");
        HttpRequestSpec req = HttpRequestSpec.builder("https://api.example.com/orders")
                .method("POST")
                .timeoutMs(5000)
                .keepAlive(false)
                .build();
        System.out.println("Built request: " + req);
    }
}

