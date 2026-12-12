// Problem 3.5: The intern() Method
// Create a runtime string via new StringBuilder("code").toString(), intern it, and verify == matches the pooled literal "code".

public class InternDemo {
    public static void main(String[] args) {
        String dynamic = new StringBuilder("co").append("de").toString();
        String pooled = "code";
        System.out.println("Before intern: " + (dynamic == pooled));
        System.out.println("After intern : " + (dynamic.intern() == pooled));
    }
}
