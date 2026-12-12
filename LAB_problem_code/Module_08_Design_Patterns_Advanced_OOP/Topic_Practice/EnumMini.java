// Problem 8.10: Enums and Their Advanced Usage
// Create an Enum Role(int level) with a method boolean isAdmin() and EnumSet usage.

import java.util.EnumSet;
enum Role { GUEST(1), USER(2), ADMIN(10); final int lvl; Role(int l) { lvl = l; } boolean isAdmin() { return lvl >= 10; } }
public class EnumMini {
    public static void main(String[] args) {
        System.out.println(Role.ADMIN.isAdmin() + " | Privileged: " + EnumSet.of(Role.USER, Role.ADMIN));
    }
}
