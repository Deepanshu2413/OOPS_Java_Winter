import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.reflect.Method;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.function.IntBinaryOperator;

public class Lab03_BehavioralPatternsAndReflection {

    // 1. Command Pattern with Undo
    interface Command {
        void execute();
        void undo();
    }

    static class TextBuffer {
        final StringBuilder content = new StringBuilder();
    }

    static class AppendCommand implements Command {
        private final TextBuffer buffer;
        private final String text;

        AppendCommand(TextBuffer buffer, String text) {
            this.buffer = buffer;
            this.text = text;
        }

        @Override public void execute() { buffer.content.append(text); }
        @Override public void undo() {
            int len = buffer.content.length();
            buffer.content.delete(len - text.length(), len);
        }
    }

    static class CommandManager {
        private final Deque<Command> history = new ArrayDeque<>();
        void run(Command cmd) { cmd.execute(); history.push(cmd); }
        void undo() { if (!history.isEmpty()) history.pop().undo(); }
    }

    // 2. Observer + State Pattern
    interface OrderObserver {
        void onStateChanged(String orderId, String newState);
    }

    interface OrderState {
        void next(PackageOrder order);
        String name();
    }

    static class OrderedState implements OrderState {
        @Override public void next(PackageOrder order) { order.setState(new ShippedState()); }
        @Override public String name() { return "ORDERED"; }
    }

    static class ShippedState implements OrderState {
        @Override public void next(PackageOrder order) { order.setState(new DeliveredState()); }
        @Override public String name() { return "SHIPPED"; }
    }

    static class DeliveredState implements OrderState {
        @Override public void next(PackageOrder order) { System.out.println("  Already delivered."); }
        @Override public String name() { return "DELIVERED"; }
    }

    static class PackageOrder {
        private final String id;
        private OrderState state = new OrderedState();
        private final List<OrderObserver> observers = new ArrayList<>();

        PackageOrder(String id) { this.id = id; }
        void addObserver(OrderObserver obs) { observers.add(obs); }
        void advance() { state.next(this); }

        void setState(OrderState newState) {
            this.state = newState;
            observers.forEach(o -> o.onStateChanged(id, newState.name()));
        }
    }

    // 3. Template Method
    abstract static class DataPipeline {
        public final void run() {
            extract();
            transform();
            load();
        }
        abstract void extract();
        abstract void transform();
        void load() { System.out.println("  [Template] Loaded into default warehouse"); }
    }

    static class JsonPipeline extends DataPipeline {
        @Override void extract() { System.out.println("  [JsonPipeline] Extracted JSON records"); }
        @Override void transform() { System.out.println("  [JsonPipeline] Normalized fields"); }
    }

    // 4. Advanced Enum with constant-specific behavior
    enum MathOp implements IntBinaryOperator {
        ADD("+") { @Override public int applyAsInt(int a, int b) { return a + b; } },
        SUB("-") { @Override public int applyAsInt(int a, int b) { return a - b; } },
        MUL("*") { @Override public int applyAsInt(int a, int b) { return a * b; } };

        final String symbol;
        MathOp(String symbol) { this.symbol = symbol; }
    }

    // 5. Custom Runtime Annotation + Reflection
    @Retention(RetentionPolicy.RUNTIME)
    @Target(ElementType.METHOD)
    @interface Audited {
        String action() default "GENERAL";
    }

    static class AccountActions {
        @Audited(action = "AUTH_LOGIN")
        public void login() {}

        public void helper() {}

        @Audited(action = "FUND_TRANSFER")
        public void transfer() {}
    }

    public static void main(String[] args) {
        System.out.println("=== 1. Command + Undo ===");
        TextBuffer buf = new TextBuffer();
        CommandManager mgr = new CommandManager();
        mgr.run(new AppendCommand(buf, "Hello "));
        mgr.run(new AppendCommand(buf, "Java!"));
        System.out.println("After edits: " + buf.content);
        mgr.undo();
        System.out.println("After undo : " + buf.content);

        System.out.println("\n=== 2. State + Observer ===");
        PackageOrder order = new PackageOrder("PKG-90");
        order.addObserver((id, st) -> System.out.println("  [SMS Alert] " + id + " -> " + st));
        order.advance();
        order.advance();

        System.out.println("\n=== 3. Template Method ===");
        new JsonPipeline().run();

        System.out.println("\n=== 4. Advanced Enum Operations ===");
        for (MathOp op : MathOp.values()) {
            System.out.printf("  10 %s 4 = %d%n", op.symbol, op.applyAsInt(10, 4));
        }

        System.out.println("\n=== 5. Reflection & Runtime Annotations ===");
        for (Method m : AccountActions.class.getDeclaredMethods()) {
            if (m.isAnnotationPresent(Audited.class)) {
                System.out.println("  Audited method: " + m.getName()
                        + " -> action=" + m.getAnnotation(Audited.class).action());
            }
        }
    }
}

