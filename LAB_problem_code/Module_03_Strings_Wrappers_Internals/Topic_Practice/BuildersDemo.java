// Problem 3.3: String, StringBuilder and StringBuffer
// Build the string "[1-2-3-4-5]" efficiently using StringBuilder and reverse a copy using StringBuffer.

public class BuildersDemo {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 1; i <= 5; i++) sb.append(i).append(i < 5 ? "-" : "");
        sb.append("]");
        StringBuffer sbuf = new StringBuffer(sb).reverse();
        System.out.println(sb + " | Reversed: " + sbuf);
    }
}
