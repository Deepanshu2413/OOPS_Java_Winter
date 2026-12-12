// Problem 7.6: Dependency Injection Fundamentals
// Demonstrate constructor dependency injection wiring an InMemoryRepo into UserManager.

interface UserRepo { void save(String u); }
class UserManager {
    private final UserRepo repo;
    UserManager(UserRepo repo) { this.repo = repo; }
    void register(String u) { repo.save(u); }
}
public class DiDemo {
    public static void main(String[] args) {
        new UserManager(u -> System.out.println("Saved: " + u)).register("asha");
    }
}
