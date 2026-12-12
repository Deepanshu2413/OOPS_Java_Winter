// Problem 10.6: String Manipulation and Object Comparison Problems
// Implement run-length string compression ("aaabcc" -> "a3b1c2") using StringBuilder.

public class CompressMini {
    static String compress(String s) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < s.length(); ) {
            int j = i;
            while (j < s.length() && s.charAt(j) == s.charAt(i)) j++;
            sb.append(s.charAt(i)).append(j - i);
            i = j;
        }
        return sb.toString();
    }
    public static void main(String[] args) { System.out.println(compress("aaabcc")); }
}
