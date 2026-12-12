// Problem 4.5: throw vs throws
// Write validateAge(int age) declaring throws Exception and using throw new Exception(...) inside its body.

public class ThrowVsThrows {
    static void validateAge(int age) throws Exception {
        if (age < 18) throw new Exception("Age must be >= 18");
    }
    public static void main(String[] args) {
        try { validateAge(16); } catch (Exception e) { System.out.println(e.getMessage()); }
    }
}
