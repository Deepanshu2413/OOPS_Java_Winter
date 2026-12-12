// Problem 8.8: Decorator vs Inheritance
// Wrap a PlainText message in a BracketDecorator dynamically at runtime to print "[Hello]".

interface TextComp { String text(); }
class PlainText implements TextComp { public String text() { return "Hello"; } }
class BracketDec implements TextComp {
    final TextComp inner; BracketDec(TextComp t) { inner = t; }
    public String text() { return "[" + inner.text() + "]"; }
}
public class DecMini { public static void main(String[] args) { System.out.println(new BracketDec(new PlainText()).text()); } }
