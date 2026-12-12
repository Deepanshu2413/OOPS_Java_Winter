import java.util.Objects;

public class Lab01_StringPoolAndBuilder {

    static boolean isAdminRole(String role) {
        return "ADMIN".equalsIgnoreCase(role); // null-safe: never throws NPE
    }

    public static void main(String[] args) {
        System.out.println("=== 1. String Immutability & Pool ===");
        String base = "Java";
        base.concat(" 23"); // ignored
        System.out.println("After ignored concat   : " + base);
        base = base.concat(" 23");
        System.out.println("After reassigned concat: " + base);

        String lit1 = "hello";
        String lit2 = "hello";
        String heap = new String("hello");
        String folded = "he" + "llo";
        final String fPrefix = "he";
        String finalFolded = fPrefix + "llo";
        String runtimeVar = "he";
        String runtimeConcat = runtimeVar + "llo";
        String interned = heap.intern();

        System.out.println("lit1 == lit2         : " + (lit1 == lit2));
        System.out.println("lit1 == heap         : " + (lit1 == heap));
        System.out.println("lit1.equals(heap)    : " + lit1.equals(heap));
        System.out.println("lit1 == folded       : " + (lit1 == folded));
        System.out.println("lit1 == finalFolded  : " + (lit1 == finalFolded));
        System.out.println("lit1 == runtimeConcat: " + (lit1 == runtimeConcat));
        System.out.println("lit1 == interned     : " + (lit1 == interned));

        System.out.println("\n=== 2. Null-Safe Comparisons ===");
        String nullRole = null;
        System.out.println("isAdminRole(null)     : " + isAdminRole(nullRole));
        System.out.println("isAdminRole(\"admin\")  : " + isAdminRole("admin"));
        System.out.println("Objects.equals(n, n)  : " + Objects.equals(null, null));

        System.out.println("\n=== 3. String '+' vs StringBuilder ===");
        int count = 2000;

        long t1 = System.nanoTime();
        String slow = "";
        for (int i = 0; i < count; i++) {
            slow += i + ",";
        }
        long plusMs = (System.nanoTime() - t1) / 1_000_000;

        long t2 = System.nanoTime();
        StringBuilder fast = new StringBuilder(count * 4);
        for (int i = 0; i < count; i++) {
            fast.append(i).append(',');
        }
        long sbMs = (System.nanoTime() - t2) / 1_000_000;

        System.out.println("Concat length=" + slow.length() + " | '+' time=" + plusMs + " ms, StringBuilder time=" + sbMs + " ms");

        StringBuilder demo = new StringBuilder("Java");
        demo.append(" 23").insert(0, "[").append("]");
        System.out.println("Formatted tag: " + demo);
        demo.deleteCharAt(0).reverse();
        System.out.println("Modified tag : " + demo);
    }
}

