// Problem 5.2: Generic Classes and Methods
// Write a generic Box<T> class and a generic static method <T> T getLast(List<T> list).

import java.util.List;
class GenericBox<T> { final T val; GenericBox(T v) { val = v; } }
public class GenMethodDemo {
    static <T> T getLast(List<T> list) { return list.get(list.size() - 1); }
    public static void main(String[] args) {
        GenericBox<String> b = new GenericBox<>("OK");
        System.out.println(b.val + " | last=" + getLast(List.of(10, 20, 30)));
    }
}
