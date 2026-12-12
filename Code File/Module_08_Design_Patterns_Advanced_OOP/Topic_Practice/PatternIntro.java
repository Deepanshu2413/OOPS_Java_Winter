// Problem 8.1: Introduction to Design Patterns
// Identify and demonstrate a simple Strategy interface used to format log lines as plain text or JSON.

interface LogFmt { String fmt(String msg); }
public class PatternIntro {
    public static void main(String[] args) {
        LogFmt json = m -> "{\"msg\":\"" + m + "\"}";
        System.out.println(json.fmt("Ready"));
    }
}
