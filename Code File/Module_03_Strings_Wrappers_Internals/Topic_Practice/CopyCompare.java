// Problem 3.10: Shallow Copy vs Deep Copy
// Demonstrate how modifying a nested Tag object in a shallow copy affects the original, whereas a deep copy remains isolated.

class Tag { String label; Tag(String l) { label = l; } }
class ItemShallow {
    Tag tag;
    ItemShallow(Tag t) { tag = t; }
    ItemShallow shallowCopy() { return new ItemShallow(this.tag); }
    ItemShallow deepCopy() { return new ItemShallow(new Tag(this.tag.label)); }
}
public class CopyCompare {
    public static void main(String[] args) {
        ItemShallow orig = new ItemShallow(new Tag("V1"));
        ItemShallow deep = orig.deepCopy(); deep.tag.label = "V2";
        System.out.println("Original after deep edit: " + orig.tag.label);
    }
}
