// Problem 5.6: Functional Interfaces
// Define @FunctionalInterface Transformer<T> with T apply(T input) and implement it with a lambda that trims and uppercases strings.

@FunctionalInterface
interface StrTransformer { String apply(String s); }
public class FuncIfDemo {
    public static void main(String[] args) {
        StrTransformer clean = s -> s.trim().toUpperCase();
        System.out.println(clean.apply("  java 21  "));
    }
}
