// Problem 5.14: Optional Class
// Write findUser(int id) returning Optional<String> and safely handle absence with map() and orElse().

import java.util.Optional;
public class OptionalDemo {
    static Optional<String> findUser(int id) { return id == 1 ? Optional.of("asha") : Optional.empty(); }
    public static void main(String[] args) {
        System.out.println(findUser(2).map(String::toUpperCase).orElse("GUEST"));
    }
}
