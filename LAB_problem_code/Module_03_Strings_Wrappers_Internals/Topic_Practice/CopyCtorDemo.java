// Problem 3.11: Object Cloning and Copy Constructors
// Write a safe copy constructor for a Team class containing a List<String> members field.

import java.util.*;
class Team {
    final String name; final List<String> members;
    Team(String name, List<String> members) { this.name = name; this.members = new ArrayList<>(members); }
    Team(Team other) { this(other.name, other.members); } // copy constructor
}
public class CopyCtorDemo {
    public static void main(String[] args) {
        Team t1 = new Team("Core", List.of("Asha"));
        Team t2 = new Team(t1); t2.members.add("Ravi");
        System.out.println("t1: " + t1.members + ", t2: " + t2.members);
    }
}
