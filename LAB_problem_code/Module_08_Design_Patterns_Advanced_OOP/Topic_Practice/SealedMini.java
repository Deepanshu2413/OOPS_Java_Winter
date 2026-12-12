// Problem 8.11: Records and Sealed Classes
// Create a sealed interface Result permits Success, Failure using records and handle both in switch.

sealed interface Res permits Ok, Err {}
record Ok(int val) implements Res {}
record Err(String msg) implements Res {}
public class SealedMini {
    public static void main(String[] args) {
        Res r = new Ok(200);
        System.out.println(switch (r) { case Ok(int v) -> "OK " + v; case Err(var m) -> "ERR " + m; });
    }
}
