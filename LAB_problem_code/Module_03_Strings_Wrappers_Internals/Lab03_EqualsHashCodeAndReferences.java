import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

public class Lab03_EqualsHashCodeAndReferences {

    static class BrokenBookKey {
        final String isbn;

        BrokenBookKey(String isbn) { this.isbn = isbn; }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof BrokenBookKey other)) return false;
            return Objects.equals(isbn, other.isbn);
        }
        // Missing hashCode() -> violates equals/hashCode contract!
    }

    static class ValidBookKey {
        final String isbn;

        ValidBookKey(String isbn) { this.isbn = isbn; }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            ValidBookKey other = (ValidBookKey) o;
            return Objects.equals(isbn, other.isbn);
        }

        @Override
        public int hashCode() {
            return Objects.hash(isbn);
        }

        @Override
        public String toString() {
            return "ValidBookKey[" + isbn + "]";
        }
    }

    static class MutableTag {
        int id;

        MutableTag(int id) { this.id = id; }

        @Override
        public boolean equals(Object o) {
            return o instanceof MutableTag m && m.id == id;
        }

        @Override
        public int hashCode() {
            return Integer.hashCode(id);
        }
    }

    static class ManagedResource implements AutoCloseable {
        private final String name;

        ManagedResource(String name) {
            this.name = name;
            System.out.println("Opened resource: " + name);
        }

        void use() {
            System.out.println("Using resource: " + name);
        }

        @Override
        public void close() {
            System.out.println("Closed resource automatically (try-with-resources): " + name);
        }
    }

    public static void main(String[] args) {
        System.out.println("=== 1. equals() & hashCode() Contract ===");
        Set<BrokenBookKey> brokenSet = new HashSet<>();
        brokenSet.add(new BrokenBookKey("978-0134685991"));
        System.out.println("BrokenBookKey contains equal key: "
                + brokenSet.contains(new BrokenBookKey("978-0134685991")));

        Set<ValidBookKey> validSet = new HashSet<>();
        validSet.add(new ValidBookKey("978-0134685991"));
        System.out.println("ValidBookKey contains equal key : "
                + validSet.contains(new ValidBookKey("978-0134685991")));

        System.out.println("\n=== 2. Mutable HashMap Key Bug ===");
        Map<MutableTag, String> cache = new HashMap<>();
        MutableTag tag = new MutableTag(101);
        cache.put(tag, "Catalog-A");
        tag.id = 202; // mutating key after insertion shifts hash bucket!
        System.out.println("Lookup after key mutation: " + cache.get(tag) + " (map size=" + cache.size() + ")");

        System.out.println("\n=== 3. Weak & Soft References ===");
        byte[] payload = new byte[1024 * 64];
        WeakReference<byte[]> weakRef = new WeakReference<>(payload);
        SoftReference<byte[]> softRef = new SoftReference<>(new byte[1024 * 64]);
        payload = null; // eligible for GC
        System.gc();
        System.out.println("WeakReference after System.gc() (null if collected): " + weakRef.get());
        System.out.println("SoftReference (retained unless low memory)       : " + (softRef.get() != null));

        System.out.println("\n=== 4. AutoCloseable vs finalize() ===");
        try (ManagedResource res = new ManagedResource("IndexReader")) {
            res.use();
        }
    }
}

